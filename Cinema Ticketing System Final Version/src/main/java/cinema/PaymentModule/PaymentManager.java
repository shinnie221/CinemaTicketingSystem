package cinema.PaymentModule;

import cinema.Others.usefulMethods;
import cinema.ShowtimeModule.ShowtimeManager;
import cinema.TicketModule.Ticket;
import cinema.UserModule.Member;
import cinema.ShowtimeModule.Showtime;
import cinema.CinemaTicketingSystem;

import java.io.File;
import java.util.Map;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.awt.image.BufferedImage;
import java.util.Random;
import javax.swing.*;
import java.awt.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

public class PaymentManager {
    public static void processPayment(Payment payment, Member currentMember, List<String> orderedSeats, Ticket currentTicket, Showtime currentShowtime){
        displayInvoice(payment,orderedSeats, currentMember);

        String redeem;
        double redeemablePrice = currentMember.getLoyaltyPoints()/100;
        double redeemedPrice =  Math.max(0, payment.getTotalPay() - redeemablePrice);

        System.out.print("\n\nYour loyalty points: " + currentMember.getLoyaltyPoints());
        boolean valid = false;

        while(!valid){
            System.out.print("\nWould you like to redeem your loyalty points? The total will be RM " + usefulMethods.green(String.valueOf(redeemedPrice)) + " (Y/N): ");
            redeem = CinemaTicketingSystem.scanner.nextLine();
            if (redeem.equalsIgnoreCase("Y")){
                if (currentMember.getLoyaltyPoints()<100){
                    System.out.println("The minimum redeemable point is " + usefulMethods.red("100") + " points, you currently only have " + currentMember.getLoyaltyPoints() + " points.");
                    System.out.print("\nEnter to continue. ");
                    CinemaTicketingSystem.scanner.nextLine();
                }
                else if (payment.getTotalPay() > redeemablePrice){
                    currentMember.setLoyaltyPoints(0);
                }
                else{
                    currentMember.setLoyaltyPoints((int) (currentMember.getLoyaltyPoints()-payment.getTotalPay()*100));
                }
                payment.setTotalPay(redeemedPrice);

                displayInvoice(payment, orderedSeats, currentMember);
                valid = true;
            }
            else if (redeem.equalsIgnoreCase("N")){
                valid = true;
            }
            else{
                System.out.println(usefulMethods.red("Please enter \"Y\" or \"N\"\n"));
            }
        }

        if (!displayPaymentMethod(payment, currentMember, orderedSeats, currentShowtime).equalsIgnoreCase("CANCEL")){
            updateLoyaltyPoints(payment, currentMember, orderedSeats, currentTicket, currentShowtime);
        }
    }

    public static void displayInvoice(Payment payment, List<String> orderedSeats, Member currentMember){
        int numOfSeats = orderedSeats.size();

        System.out.println("\n\t\t\t\t================= PAYMENT INVOICE =================\n");
        System.out.println("\t\t\t\tMovie  : " + payment.getMovieName());
        System.out.println("\t\t\t\tHall   : " + payment.getHall());
        System.out.println("\t\t\t\tDate   : " + payment.getDate());
        System.out.println("\t\t\t\tTime   : " + payment.getTime());
        System.out.println("\t\t\t\tSeat(s): " + payment.getReservedSeats());
        System.out.println("\n\t\t\t\t-------------------------------------------------\n");
        System.out.println("\t\t\t\tSeats x " + numOfSeats);
        System.out.printf("\t\t\t\tTicket Price   : \t\tRM %.2f\n", payment.getTotalPay()-1);
        System.out.print("\t\t\t\tProcessing Fee : \t\tRM  1.00\n");
        System.out.println("\n\t\t\t\t-------------------------------------------------");
        System.out.printf("\t\t\t\tTotal Amount\t: \t\tRM %.2f\n", payment.getTotalPay());
        System.out.println("\n\n\t\t\t\t=================================================\n"); 
    }

    public static String processCardPayment (Member currentMember, Payment payment){

        while (true) {
            System.out.println("\nEnter credit card details:");
            System.out.print("Card Number (16 digits): ");
            String cardNum = CinemaTicketingSystem.scanner.nextLine();
            System.out.print("Expiry Date (MM/YY): ");
            String expDate = CinemaTicketingSystem.scanner.nextLine();
            System.out.print("CVV: ");
            String cvv = CinemaTicketingSystem.scanner.nextLine();

            if (cardNum.matches("^[0-9]{16}$") && expDate.matches("\\d{2}/\\d{2}") && cvv.matches("^[0-9]{3}$")) {
                System.out.println(usefulMethods.green("\nPayment Successful! Thank you for your purchase."));
                printTicket(payment);
                return "";
            }
            else {
                System.out.println(usefulMethods.red("Invalid card details! Please try again."));
            }    
    }
}

    public static String processQRPayment(Member currentMember, Payment payment){
        boolean valid = false;

        while (!valid) {
            valid = true;
            printQRCode();
            System.out.println("\nScan the QR code to complete payment.");
            System.out.print("\nDid the QR payment succeed? (Y/N): ");
            String confirm = CinemaTicketingSystem.scanner.nextLine();

            if (confirm.equalsIgnoreCase("Y")) {
                System.out.println("\nPayment Successful! Thank you for your purchase.");
                printTicket(payment);
                return "";
            } 
            else if(confirm.equalsIgnoreCase("N")){
                System.out.println(usefulMethods.red("\nPayment was unsuccessful. Please try again."));
                usefulMethods.waitForSeconds(1);
                return "no";
            }
            else{
                System.out.println(usefulMethods.red("Please enter \"Y\" or \"N\". "));
                usefulMethods.waitForSeconds(1);
                valid = false;
            }
        }
        return "";
    }

    public static void printQRCode() {
        try {
            int size = 300;
            String data = "00020201021126440014A0000006150001010689005302121113569992165204000053034585802MY5912CHENGSHINNIE6002MY6213060944231500663047469";
            BitMatrix matrix = new MultiFormatWriter().encode(data, BarcodeFormat.QR_CODE, size, size);
            BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(matrix);

            JFrame frame = new JFrame("Scan to Pay");
            frame.setSize(size, size + 50);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            JLabel qrLabel = new JLabel(new ImageIcon(qrImage));
            JLabel instruction = new JLabel("TARCINEMA TICKETING", SwingConstants.CENTER);
            instruction.setFont(new Font("Arial", Font.BOLD, 16));
            JLabel tng = new JLabel("(DuitNow/TNG)", SwingConstants.CENTER);
            tng.setFont(new Font("Arial", Font.BOLD, 14));
            JPanel instructionPanel = new JPanel();
            instructionPanel.setLayout(new GridLayout(2, 1)); 
            instructionPanel.add(instruction);
            instructionPanel.add(tng);
            JButton closeButton = new JButton("Close");

            closeButton.addActionListener(e -> frame.dispose());

            frame.add(instructionPanel, BorderLayout.NORTH);
            frame.add(qrLabel, BorderLayout.CENTER);
            frame.add(closeButton, BorderLayout.SOUTH);
            frame.setAlwaysOnTop(true);
            frame.setVisible(true);
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }

    public static void printTicket(Payment payment){
        Random random = new Random();
        int transactionId = 100000 + random.nextInt(999999); 

        System.out.println("\n==================================================");
        System.out.println("| MOVIE TICKET                                   |");
        System.out.println("==================================================");
        System.out.println("|                                                |");
        printBarcode();
        System.out.println("|                                                |");
        System.out.printf("| Movie       : %-32s |\n", payment.getMovieName());
        System.out.printf("| Time        : %-7s   Date   : %-8s    |\n", payment.getTime(),payment.getDate());
        System.out.printf("| Seat No     : %-32s |\n", payment.getReservedSeats());
        System.out.printf("| Amount Paid : RM %-29.2f |\n", payment.getTotalPay());
        System.out.printf("| Confirmation ID : %-28d |\n", transactionId);
        System.out.println("|                                                |");
        System.out.println("|/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\/\\|\n");
    }
    
    public static void printBarcode(){
        String data = "1005822345678";
        int width = 5; 
        int height = 2; 
        try {
            BitMatrix matrix = new MultiFormatWriter().encode(data, BarcodeFormat.CODE_128, width, height);

            for (int y = 0; y < 2; y++) {
                System.out.print("|  ");
                for (int x = 0; x < 41; x++) {
                    System.out.print(matrix.get(x, y) ? "█" : " "); 
                }
                System.out.println("     |");
            }
        } catch (WriterException e) {
            System.out.println(" Error generating Barcode: " + e.getMessage());
        }
    }

    public static String displayPaymentMethod(Payment payment, Member currentMember, List<String> orderedSeats, Showtime currentShowtime) {
        String cancelReason;
        String paymentMethod;
        
        while (true){
            System.out.println("\nSelect Payment Method:");
            System.out.println("1 - Card Payment");
            System.out.println("2 - QR Code Payment");
            System.out.println("3 - Cancel Payment");
            
            do{
                System.out.print("\nChoose: ");
                paymentMethod = CinemaTicketingSystem.scanner.nextLine();

                if (!paymentMethod.equals("1") && !paymentMethod.equals("2") && !paymentMethod.equals("3")){  //If invalid payment method
                    System.out.println(usefulMethods.red("Please select a valid payment method.") + "\n");
                }
            }while(!paymentMethod.equalsIgnoreCase("1") && !paymentMethod.equalsIgnoreCase("2") && !paymentMethod.equals("3"));
            
            switch (paymentMethod) {
                case "1":
                    return processCardPayment(currentMember, payment);
                case "2":
                    String done = processQRPayment(currentMember, payment);
                    if (done.equals("")){
                        return done;
                    }
                    break;
                case "3":
                    System.out.print(usefulMethods.red("Are you sure you want to cancel payment? ")+ "(Y/N): ");
                    String confirmation = CinemaTicketingSystem.scanner.nextLine();

                    if (confirmation.equalsIgnoreCase("Y")){
                        System.out.print("Kindly state the reason for your cancellation: ");
                        cancelReason = CinemaTicketingSystem.scanner.nextLine();
                        System.out.println("\nPayment cancelled successfully. Exiting...");
                        updateCancellation(currentShowtime, currentMember, cancelReason);
                        orderedSeats.clear();
                        usefulMethods.waitForSeconds(2);
                        return "CANCEL";
                    }
                    else if(confirmation.equalsIgnoreCase("N")){
                        break;
                    }
                    else{
                        System.out.println(usefulMethods.red("Please enter a valid input."));
                        usefulMethods.waitForSeconds(1);
                        break;
                    }
                default:
                    System.out.println("\nInvalid choice. Please try again.");
                    return "CANCEL"; 
            }
        }
    }

    public static void updateLoyaltyPoints(Payment payment, Member currentMember, List<String> orderedSeats, Ticket currentTicket, Showtime currentShowtime ){
        
        int pointsEarned = (int) payment.getTotalPay();
        currentMember.setLoyaltyPoints(currentMember.getLoyaltyPoints() + pointsEarned);
        System.out.println("\nLoyalty points earned: " + pointsEarned);
        System.out.println("Total loyalty points: " + currentMember.getLoyaltyPoints());

        System.out.print("\nEnter to continue. ");
        CinemaTicketingSystem.scanner.nextLine();

        ShowtimeManager.updateFiles(currentShowtime, currentTicket, currentMember, orderedSeats);
        orderedSeats.clear();
    }

    public static void updateCancellation (Showtime currentShowtime, Member currentMember, String cancelReason){
        ObjectMapper objectMapper = new ObjectMapper();

        try{
            Map<String, List<Map<String,Object>>> cancellations = objectMapper.readValue(new File("data/Cancel.json"),
                                                                                        new TypeReference <Map<String,List<Map<String,Object>>>>() {}
                                                                                        );
            List<Map<String,Object>> listOfCancellations = cancellations.get("cancellations");
            Map<String, Object> newCancellation = new HashMap<>();

            newCancellation.put("movie", currentShowtime.getMovieName());
            newCancellation.put("showtimeId", currentShowtime.getShowtimeId());
            newCancellation.put("hall", currentShowtime.getHall());
            newCancellation.put("member", currentMember.getName());
            newCancellation.put("cancelReason", cancelReason);

            listOfCancellations.add(newCancellation);

            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File("data/Cancel.json"), cancellations);
            

        }catch (IOException e) {
            System.out.println("Error reading Cancellation.json: " + e.getMessage());
        }

    }
}