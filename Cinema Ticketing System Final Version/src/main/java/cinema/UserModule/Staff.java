package cinema.UserModule;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import cinema.CinemaTicketingSystem;
import cinema.Others.usefulMethods;

public class Staff extends People {
    public Staff(String name, String password){
        super(name,password);
    }

    public static void modifyMemberDetails(){
        System.out.print("\033[H\033[2J");
        ObjectMapper objectMapper = new ObjectMapper();


        try {
            Map<String, Map<String, Object>> membersData = objectMapper.readValue(
                    new File("data/Members.json"),
                    new TypeReference<Map<String, Map<String, Object>>>() {}
            );


            int count = 1;


            System.out.println("All users in our system :\n");
            for (String username : membersData.keySet()){
                System.out.println(count + ". " + username);
                count++;
            }
            String usernameToModify;
            do {
                System.out.print("\nEnter member username to modify(\"e\" to exit): ");
                usernameToModify = CinemaTicketingSystem.scanner.nextLine().trim();

                if (usernameToModify.equalsIgnoreCase("E")) {
                    return;
                }
                else if (usernameToModify.isEmpty()) {
                    System.out.println(usefulMethods.red("Username cannot be empty!"));
                } else if (usernameToModify.length() < 3) {
                    System.out.println(usefulMethods.red("Username must be at least 3 characters long!"));
                } else if (!usernameToModify.matches("[a-zA-Z0-9_]+")) {
                    System.out.println(usefulMethods.red("Username can only contain letters, numbers, and underscores!"));
                }
            } while (usernameToModify.isEmpty() || usernameToModify.length() < 3 || !usernameToModify.matches("[a-zA-Z0-9_]+"));

            if (membersData.containsKey(usernameToModify)) {
                Map<String, Object> memberData = membersData.get(usernameToModify);
                String oldPassword = (String) memberData.get("password");
                String newPassword = oldPassword;
                String newUsername = usernameToModify;
                boolean valid = false;

                System.out.println("\nMember Details:");
                System.out.println("Username: " + usernameToModify);
                System.out.println("Password: " + oldPassword);

                do {
                    System.out.print("\nModify member's username? (Y/N): ");
                    String choice = CinemaTicketingSystem.scanner.nextLine();

                    if (choice.trim().equalsIgnoreCase("Y")){
                        do {
                            System.out.print("Enter new username: ");
                            newUsername = CinemaTicketingSystem.scanner.nextLine().trim();
       
                            if (newUsername.isEmpty()) {
                                System.out.println(usefulMethods.red("Username cannot be empty!"));
                            } else if (newUsername.length() < 3) {
                                System.out.println(usefulMethods.red("Username must be at least 3 characters long!"));
                            } else if (!newUsername.matches("[a-zA-Z0-9_]+")) {
                                System.out.println(usefulMethods.red("Username can only contain letters, numbers, and underscores!"));
                            } else if (newUsername.equals(usernameToModify)) {
                                System.out.println(usefulMethods.red("New username cannot be the same as the current username!"));
                            } else if (membersData.containsKey(newUsername)) {
                                System.out.println(usefulMethods.red("Username already exists!"));
                            } else {
                                do{
                                    System.out.print("\nModify user's password? (Y/N): ");
                                    choice = CinemaTicketingSystem.scanner.nextLine();

                                    if (choice.trim().equalsIgnoreCase("Y")){                          
                                        do {
                                            System.out.print("Enter new password: ");
                                            newPassword = CinemaTicketingSystem.scanner.nextLine().trim();
                       
                                            if (newPassword.isEmpty()) {
                                                System.out.println(usefulMethods.red("Password cannot be empty!"));
                                            } else if (newPassword.length() < 6) {
                                                System.out.println(usefulMethods.red("Password must be at least 6 characters long!"));
                                            } else if (!newPassword.matches(".*[A-Za-z]+.*")) {
                                                System.out.println(usefulMethods.red("Password must contain at least one letter!"));
                                            } else if (!newPassword.matches(".*[0-9]+.*")) {
                                                System.out.println(usefulMethods.red("Password must contain at least one number!"));
                                            } else if (newPassword.equals(oldPassword)) {
                                                System.out.println(usefulMethods.red("New password cannot be the same as the current password!"));
                                            } else {
                                                valid = true;
                                                break;
                                            }
                                        } while (true);
                                        break;
                                    }else if (choice.trim().equalsIgnoreCase("N")){
                                        valid = true;
                                        break;
                                    }
                                    else{
                                        System.out.print(usefulMethods.red("Enter \'Y\' or \'N\' only!"));
                                        usefulMethods.waitForSeconds(1);
                                    }
                                }while (!valid);
                            }
                        } while (!valid);
                    }
                    else if (choice.trim().equalsIgnoreCase("N")){
                        do{
                            System.out.print("\nModify member's password? (Y/N): ");
                            choice = CinemaTicketingSystem.scanner.nextLine();

                            if (choice.trim().equalsIgnoreCase("Y")){
                                do {
                                    System.out.print("Enter new password: ");
                                    newPassword = CinemaTicketingSystem.scanner.nextLine().trim();
               
                                    if (newPassword.isEmpty()) {
                                        System.out.println(usefulMethods.red("Password cannot be empty!"));
                                    } else if (newPassword.length() < 6) {
                                        System.out.println(usefulMethods.red("Password must be at least 6 characters long!"));
                                    } else if (!newPassword.matches(".*[A-Za-z]+.*")) {
                                        System.out.println(usefulMethods.red("Password must contain at least one letter!"));
                                    } else if (!newPassword.matches(".*[0-9]+.*")) {
                                        System.out.println(usefulMethods.red("Password must contain at least one number!"));
                                    } else if (newPassword.equals(oldPassword)) {
                                        System.out.println(usefulMethods.red("New password cannot be the same as the current password!"));
                                    } else {
                                        valid = true;
                                        break;
                                    }
                                } while (true);
                            }
                            else{
                                System.out.print(usefulMethods.red("Enter \'Y\' or \'N\' only!"));
                                usefulMethods.waitForSeconds(1);
                            }
                    }while (!valid );
                    }else{
                        System.out.print(usefulMethods.red("Enter \'Y\' or \'N\' only!"));
                        usefulMethods.waitForSeconds(1);
                    }
                }while (!valid);

                    // Update member data
                    Map<String, Object> updatedMemberData = new HashMap<>(memberData);
                    updatedMemberData.put("password", newPassword);
                    membersData.remove(usernameToModify);
                    membersData.put(newUsername, updatedMemberData);

                    objectMapper.writeValue(new File("data/Members.json"), membersData);

                    System.out.println(usefulMethods.green("Member details updated successfully!"));
                    usefulMethods.waitForSeconds(1);
                } else {
                    System.out.println(usefulMethods.red("Member not found!"));
                    usefulMethods.waitForSeconds(1);
                }
            } catch (IOException e) {
                System.out.println(usefulMethods.red("Error accessing member data!"));
        }
    }

    public static void deleteMemberAccount() {
        System.out.print("\033[H\033[2J");
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            Map<String, Map<String, Object>> membersData = objectMapper.readValue(
                    new File("data/Members.json"),
                    new TypeReference<Map<String, Map<String, Object>>>() {}
            );

            int count = 1;
            System.out.println("All members in the system:\n");
            for (String username : membersData.keySet()) {
                System.out.println(count + ". " + username);
                count++;
            }

            String choice;
            boolean valid = false;
            do {
                System.out.print("\nEnter member number to delete (or 'e' to exit): ");
                choice = CinemaTicketingSystem.scanner.nextLine().trim();

                if (choice.equalsIgnoreCase("e")) {
                    return;
                }

                try {
                    int selection = Integer.parseInt(choice);
                    if (selection >= 1 && selection <= membersData.size()) {
                        valid = true;
                    } else {
                        System.out.println(usefulMethods.red("Please select a valid number."));
                        usefulMethods.waitForSeconds(1);
                    }
                } catch (NumberFormatException e) {
                    System.out.println(usefulMethods.red("Invalid input. Enter a number or 'e' to exit."));
                    usefulMethods.waitForSeconds(1);
                }
            } while (!valid);

            int selection = Integer.parseInt(choice);
            String usernameToDelete = new ArrayList<>(membersData.keySet()).get(selection - 1);

            System.out.print("\nConfirm deletion of member '" + usernameToDelete + "'? (Y/N): ");
            String confirm = CinemaTicketingSystem.scanner.nextLine().trim();

            if (confirm.equalsIgnoreCase("Y")) {
                membersData.remove(usernameToDelete);
                objectMapper.writeValue(new File("data/Members.json"), membersData);
                System.out.println(usefulMethods.green("Member account deleted successfully!"));
            } else {
                System.out.println(usefulMethods.red("Deletion cancelled."));
            }
            usefulMethods.waitForSeconds(1);

        } catch (IOException e) {
            System.out.println(usefulMethods.red("Error accessing member data: " + e.getMessage()));
            usefulMethods.waitForSeconds(1);
        }
    }

    public static String addMember(){
        System.out.print("\033[H\033[2J");
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            Map<String, Map<String, Object>> membersData = objectMapper.readValue(
                    new File("data/Members.json"),
                    new TypeReference<Map<String, Map<String, Object>>>() {}
            );

            System.out.println("\n░█▄█░█▀▀░█▄█░█▀▄░█▀▀░█▀▄░░░█▀▄░█▀▀░█▀▀░▀█▀░█▀▀░▀█▀░█▀▀░█▀▄░█▀█░▀█▀░▀█▀░█▀█░█▀█\r\n" + //
                                "░█░█░█▀▀░█░█░█▀▄░█▀▀░█▀▄░░░█▀▄░█▀▀░█░█░░█░░▀▀█░░█░░█▀▀░█▀▄░█▀█░░█░░░█░░█░█░█░█\r\n" + //
                                "░▀░▀░▀▀▀░▀░▀░▀▀░░▀▀▀░▀░▀░░░▀░▀░▀▀▀░▀▀▀░▀▀▀░▀▀▀░░▀░░▀▀▀░▀░▀░▀░▀░░▀░░▀▀▀░▀▀▀░▀░▀\n");

            String name;
            boolean valid = false;
            do {
                System.out.print("Username ('e' to exit): ");
                name = CinemaTicketingSystem.scanner.nextLine().trim();

                if (name.equalsIgnoreCase("e")) {
                    return "L"; 
                }
                else if(name.isEmpty()){
                    System.out.println(usefulMethods.red("Username cannot be empty!\n"));
                }
                else{
                    valid = true;
                }
            }while (!valid);

            valid = false;

            String password;

            do{
                System.out.print("Enter password (or 'e' to exit): ");
                password = CinemaTicketingSystem.scanner.nextLine().trim();

                if (password.equalsIgnoreCase("e")) {
                    return "L";
                }
                else if(password.isEmpty()){
                    System.out.println(usefulMethods.red("Username cannot be empty!\n"));
                }
                else{
                    valid = true;
                }            
            }while(!valid);

            String confirmPassword;

            do {
                System.out.print("Confirm password: ");
                confirmPassword = CinemaTicketingSystem.scanner.nextLine().trim();
            
                if (!confirmPassword.equals(password)) {
                    System.out.println(usefulMethods.red("Passwords do not match! Please try again.\n"));
                    valid = false;
                    // Ask for both password and confirmation again
                    do {
                        System.out.print("Enter password (or 'e' to exit): ");
                        password = CinemaTicketingSystem.scanner.nextLine().trim();
            
                        if (password.equalsIgnoreCase("e")) {
                            return "L";
                        } else if (password.isEmpty()) {
                            System.out.println(usefulMethods.red("Password cannot be empty!\n"));
                        } else {
                            System.out.print("Confirm password: ");
                            confirmPassword = CinemaTicketingSystem.scanner.nextLine().trim();
                            if (confirmPassword.equals(password)) {
                                valid = true;
                            } else {
                                System.out.println(usefulMethods.red("Passwords do not match! Please try again.\n"));
                                valid = false;
                            }
                        }
                    } while (!valid);
                    break;
                }
            
            } while (!confirmPassword.equals(password));

            //ADD new memebr name and password to members data
            Map<String, Object> newMemberData = new HashMap<>();
            newMemberData.put("password", password);
            newMemberData.put("tickets", new ArrayList<>());
            newMemberData.put("name", name);
            newMemberData.put("loyaltyPoints", 0);

            membersData.put(name, newMemberData);

            // Write members data into file
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(
                new File("data/Members.json"), membersData
            );

            System.out.println(usefulMethods.green("Member added successfully."));
            usefulMethods.waitForSeconds(1);
            return "L";

        }catch (IOException e) {
            System.out.println(usefulMethods.red("Error accessing member data: " + e.getMessage()));
            usefulMethods.waitForSeconds(1);
            return "L";
        }
    }
}
