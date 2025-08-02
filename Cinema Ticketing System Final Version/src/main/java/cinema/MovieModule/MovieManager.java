package cinema.MovieModule;
import cinema.ShowtimeModule.Showtime;
import cinema.CinemaTicketingSystem;
import cinema.Others.usefulMethods;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

public class MovieManager {
    public static String nowShowing(Movie currentMovie, Map<String,Movie> movies) {
        boolean actionValidity = false;
        ObjectMapper objectMapper = new ObjectMapper();

        try{
            Map<String,Map<String, Object>> moviesData = objectMapper.readValue(new File("data/Movies.json"),
                                                                   new TypeReference<Map<String,  Map<String, Object>>>() {}); // Read Movies.json file into a Map. 

            for(Map.Entry<String,Map<String,Object>> movieData : moviesData.entrySet()){        // For each movie in Movies.json

                String movieName = movieData.getKey();   

                Map<String,Object> movie = (Map<String, Object>) movieData.getValue();               
                movies.put(movieName, new Movie((String)movie.get("logo"), movieName, 
                                                (String)movie.get("description"),                // This map store movie name as its key,                        
                                                (String)movie.get("duration"),                   // and a movie object as its value.
                                                (String)movie.get("genre"),
                                                (String)movie.get("language"),
                                                (String)movie.get("rating"), 
                                                (double)movie.get("sales"),
                                                new ArrayList<>()));
            }
        }catch (IOException e) {
            e.printStackTrace();
        }

        String nowShowing = "\033[33m" + "\t\t\t\t\t\t\t******************************************************************************\r\n" + "\033[0m" + //
                                "\t\t\t\t\t\t\t*         _   __                 _____ __                  _                 *\r\n" + //
                                "\t\t\t\t\t\t\t*        / | / /___ _      __   / ___// /_  ____ _      __(_)___  ____ _     *\r\n" + //
                                "\t\t\t\t\t\t\t*       /  |/ / __ \\ | /| / /   \\__ \\/ __ \\/ __ \\ | /| / / / __ \\/ __ `/     *\r\n" + //
                                "\t\t\t\t\t\t\t*      / /|  / /_/ / |/ |/ /   ___/ / / / / /_/ / |/ |/ / / / / / /_/ /      *\r\n" + //
                                "\t\t\t\t\t\t\t*     /_/ |_/\\____/|__/|__/   /____/_/ /_/\\____/|__/|__/_/_/ /_/\\__, /       *\r\n" + //
                                "\t\t\t\t\t\t\t*                                                              /____/        *\r\n" + //
                                "\033[33m" + "\t\t\t\t\t\t\t******************************************************************************\r\n" + "\033[0m" +//
        "";
        


    String batman = 
  " _     _     _   \n" +
  "|     / |     |  ████████████████████████████████████████████████████████████" +
"\n|     | |     |  ██                                                        ██" + "\t\t\t\t" + usefulMethods.bold("█▓     Batman     ▓█") +
"\n|     | |     |  ██                                                        ██" + 
"\n|_    |_|    _|  ██                                                        ██" + "\t\t\t\tGenre: " + movies.get("Batman").getGenre() +
"\n                 ██"+usefulMethods.grey("                         █    █                         ")+"██" + 
"\n                 ██"+usefulMethods.grey("           █████         ██████         █████           ")+"██" + "\t\t\t\tLanguage: " + movies.get("Batman").getLanguage() +
"\n                 ██"+usefulMethods.grey("        ████████         ██████         ████████        ")+"██" +
"\n                 ██"+usefulMethods.grey("     ████████████       ████████       ████████████     ")+"██" + "\t\t\t\tDuration: " + movies.get("Batman").getDuration() +
"\n                 ██"+usefulMethods.grey("    ████████████████████████████████████████████████    ")+"██" +
"\n                 ██"+usefulMethods.grey("   ██████████████████████████████████████████████████   ")+"██" + "\t\t\t\tRating: " + movies.get("Batman").getRating() + "/5" +
"\n                 ██"+usefulMethods.grey("    ████████████████████████████████████████████████    ")+"██" +
"\n                 ██"+usefulMethods.grey("     ██████████████████████████████████████████████     ")+"██" + 
"\n                 ██"+usefulMethods.grey("      █████     ███     █████████   ███      █████      ")+"██" +
"\n                 ██"+usefulMethods.grey("       ████               ████               ████       ")+"██" +
"\n                 ██"+usefulMethods.grey("           █               ██               █           ")+"██" +               
"\n                 ██                                                        ██" +
"\n                 ██                                                        ██" +
"\n                 ██                                                        ██" +
"\n                 ████████████████████████████████████████████████████████████";

   
    String jurassic = 
  " _   ____    _\n" +
  "|   |___ \\    |  ████████████████████████████████████████████████████████████" +
"\n|     __) |   |  ██                                                        ██" + "\t\t\t\t" + usefulMethods.bold("█▓     Jurassic Park     ▓█") +
"\n|    / __/    |  ██                    █████████                           ██" +
"\n|_  |_____|  _|  ██                  █████████████████                     ██" + "\t\t\t\tGenre: " + movies.get("Jurassic Park").getGenre() +
"\n                 ██                ████████████████████                    ██" +
"\n                 ██                ███████████████ ███████                 ██" + "\t\t\t\tLanguage: " + movies.get("Jurassic Park").getLanguage() +
"\n                 ██               █████████████████████ █████              ██" +
"\n                 ██              ██████████████████████  ████████          ██" + "\t\t\t\tDuration: " + movies.get("Jurassic Park").getDuration() +
"\n                 ██             ██████████████████████████████████         ██" +
"\n                 ██       ████████████████████████    █████████████        ██" + "\t\t\t\tRating: " + movies.get("Jurassic Park").getRating() + "/5" +
"\n                 ██       ██████████████ █████████     ████████████        ██" +
"\n                 ██       ██████████████  ██████████           █           ██" + 
"\n                 ██        ███████ █  ████  █████████  █                   ██" +
"\n                 ██         █████  █  ██████    ██████████                 ██" +
"\n                 ██         ████    ███████      █████████                 ██" +
"\n                 ██          ███████████████        █████                  ██" +
"\n                 ██           ██████████    █                              ██" +
"\n                 ██             █████                                      ██" +
"\n                 ████████████████████████████████████████████████████████████"    
        ;

    String starwars =   
  " _   ____    _   \n" +
  "|   |__  \\    |  ████████████████████████████████████████████████████████████" +
"\n|     _)  |   |  ██                                                        ██" + "\t\t\t\t" + usefulMethods.bold("█▓     Starwars     ▓█") +
"\n|    |_  <    |  ██                                                        ██" +
"\n|    __)  |   |  ██                                                        ██" + "\t\t\t\tGenre: " + movies.get("Starwars").getGenre() +
"\n|_  |____/   _|  ██"+usefulMethods.yellow("      █████████ █████████    ████       █████████")+"       ██" +
"\n                 ██"+usefulMethods.yellow("     ████          ██       ██  ██      ███    ██")+"       ██" + "\t\t\t\tLanguage: " + movies.get("Starwars").getLanguage() +
"\n                 ██"+usefulMethods.yellow("       ████        ██      ██    ██     █████████")+"       ██" +
"\n                 ██"+usefulMethods.yellow("         ████      ██     ██████████    ███  ███")+"        ██" + "\t\t\t\tDuration: " + movies.get("Starwars").getDuration() +
"\n                 ██"+usefulMethods.yellow("    ████████       ██    ██        ██   ███   ██████")+"    ██" +
"\n                 ██                                                        ██" + "\t\t\t\tRating: " + movies.get("Starwars").getRating() + "/5" +
"\n                 ██"+usefulMethods.yellow("   ████          ████  ████      █████████     ██████")+"   ██" +              
"\n                 ██"+usefulMethods.yellow("    ████        ████  ██  ██     ███    ███   ███       ")+"██" +                  
"\n                 ██"+usefulMethods.yellow("     ████  ██  ████  ██    ██    █████████      ███     ")+"██" +                 
"\n                 ██"+usefulMethods.yellow("      █████  █████  ██████████   ███  ███        ███    ")+"██" +                 
"\n                 ██"+usefulMethods.yellow("       ███    ███  ██        ██  ███   █████  ███████   ")+"██" +                 
"\n                 ██                                                        ██" +                 
"\n                 ██                                                        ██" +                 
"\n                 ██                                                        ██" +                 
"\n                 ████████████████████████████████████████████████████████████"
        ;

    String avengers = 
    " _    ____   _   \n" +
    "|    / /| |   |  ████████████████████████████████████████████████████████████\n" +
    "|   / /_| |   |  ██                                                        ██  " + "\t\t\t\t" + usefulMethods.bold("█▓     Avengers     ▓█") + "\n" +
    "|  |____  |   |  ██"+usefulMethods.red("                            ███████")+"                     ██\n" +
    "|       | |   |  ██                   █████"+usefulMethods.red("  █████████")+" ████                ██  " + "\t\t\t\tGenre: " + movies.get("Avengers").getGenre() + "\n" +
    "|_      |_|  _|  ██                ███     "+usefulMethods.red("█████  ████")+"     ██              ██\n" + 
    "                 ██              ██       "+usefulMethods.red("████    ████")+"       ██            ██  " + "\t\t\t\tLanguage: " + movies.get("Avengers").getLanguage() + "\n" +
    "                 ██            ██        "+usefulMethods.red("████     ████")+"         ██          ██\n" + 
    "                 ██           ██        "+usefulMethods.red("████      ████")+"          ██         ██  " + "\t\t\t\tDuration: " + movies.get("Avengers").getDuration() + "\n" +
    "                 ██          ██        "+usefulMethods.red("████       ████")+"           ██        ██\n" +
    "                 ██          ██       "+usefulMethods.red("████        ████")+"           ██        ██  " + "\t\t\t\tRating: " + movies.get("Avengers").getRating() + "/5" + "\n" + 
    "                 ██          ██      "+usefulMethods.red("█████████████████")+"           ██        ██\n" +
    "                 ██          ██     "+usefulMethods.red("██████████████████")+"           ██        ██\n" + 
    "                 ██           ██   "+usefulMethods.red("████           ████")+"         ██          ██\n" +
    "                 ██               "+usefulMethods.red("████            ████")+"       ██            ██\n" +
    "                 ██              "+usefulMethods.red("█████            ████")+"     ██              ██\n" +
    "                 ██             "+usefulMethods.red("████")+"   ██"+"█               ██\n" +
    "                 ██                      ████████████████                  ██\n" +
    "                 ██                                                        ██\n" +
    "                 ████████████████████████████████████████████████████████████" 
    ;

    String barbie = 
    " _  ______   _   \n" +
    "|  |  ____|   |  ████████████████████████████████████████████████████████████\n" +
    "|  |  |___    |  ██                                                        ██  " + "\t\t\t\t" + usefulMethods.bold("█▓     Barbie     ▓█") + "\n" +
    "|  |____  |   |  ██                                                        ██\n" +
    "|   ____| |   |  ██                                                        ██  " + "\t\t\t\tGenre: " + movies.get("Barbie").getGenre() + "\n" +
    "|_ |______|  _|  ██                                                        ██\n" +
    "                 ██"+usefulMethods.pink("     ███████                                            ")+"██  " + "\t\t\t\tLanguage: " + movies.get("Barbie").getLanguage() + "\n" +
    "                 ██"+usefulMethods.pink("     ██     ██                  ██                      ")+"██\n" + 
    "                 ██"+usefulMethods.pink("     ██      ██                 ██        ██            ")+"██  " + "\t\t\t\tDuration: " + movies.get("Barbie").getDuration() + "\n" +
    "                 ██"+usefulMethods.pink("     ██     ██                  ██                      ")+"██\n" + 
    "                 ██"+usefulMethods.pink("     ███████      █████  █████  ██████    ██   █████")+"    ██  " + "\t\t\t\tRating: " + movies.get("Barbie").getRating() + "/5" + "\n" + 
    "                 ██"+usefulMethods.pink("     ██     ██   █    █  ██     ██    ██  ██  █     █   ")+"██\n" +
    "                 ██"+usefulMethods.pink("     ██      ██ █     █  ██     ██     ██ ██  ██████    ")+"██\n" + 
    "                 ██"+usefulMethods.pink("     ██     ██   █    █  ██     ██    ██  ██  █         ")+"██\n" +
    "                 ██"+usefulMethods.pink("     ███████      ██████ ██     ██████    ██   ██████   ")+"██\n" + 
    "                 ██                                                        ██\n" +
    "                 ██                                                        ██\n" +
    "                 ██                                                        ██\n" +
    "                 ██                                                        ██\n" +
    "                 ████████████████████████████████████████████████████████████"
    ;

    String minions = 
    " _  ______   _   \n" +
    "|  |  ____|   |  ████████████████████████████████████████████████████████████\n" +
    "|  |  |___    |  ██                      ██      ██     ██                 ██  " + "\t\t\t\t" + usefulMethods.bold("█▓     Minions     ▓█") + "\n" +
    "|  |  __  |   |  ██                         ██   ██   ██                   ██\n" +
    "|  | |__| |   |  ██"+usefulMethods.yellow("                 ████████████████████████████           ")+"██  " + "\t\t\t\tGenre: " + movies.get("Minions").getGenre() + "\n" +
    "|_ |______|  _|  ██"+usefulMethods.yellow("               █                             █          ")+"██\n" +
    "                 ██"+usefulMethods.yellow("             █                                 █        ")+"██  " + "\t\t\t\tLanguage: " + movies.get("Minions").getLanguage() + "\n" +
    "                 ██"+usefulMethods.yellow("            █                                   █       ")+"██\n" +
    "                 ██"+usefulMethods.yellow("           █                                     █      ")+"██  " + "\t\t\t\tDuration: " + movies.get("Minions").getDuration() + "\n" +
    "                 ██"+usefulMethods.yellow("          █")+usefulMethods.blue("      █████████       █████████")+usefulMethods.yellow("        █     ")+"██\n" +
    "                 ██"+usefulMethods.yellow("         █")+"      █         █     █         █        "+usefulMethods.yellow("█")+    "    ██  " + "\t\t\t\tRating: " + movies.get("Minions").getRating() + "/5" + "\n" + 
    "                 ██"+usefulMethods.yellow("         █")+"     █           █   █           █       "+usefulMethods.yellow("█")+"    ██\n" +
    "                 ██"+usefulMethods.brown("        ███████")+"█     █████"+usefulMethods.brown(" █████")+"     █████"+usefulMethods.brown(" ████████")+usefulMethods.yellow("█")+"    ██\n" +
    "                 ██"+usefulMethods.brown("        ███████")+"█     █   █"+usefulMethods.brown(" █████")+"     █   █"+usefulMethods.brown(" ████████")+usefulMethods.yellow("█")+"    ██\n" + 
    "                 ██"+usefulMethods.yellow("         █")+"     █     █████ █   █     █████ █       "+usefulMethods.yellow("█")+"    ██\n" +
    "                 ██"+usefulMethods.yellow("         █")+"      █         █     █         █        "+usefulMethods.yellow("█")+"    ██\n" +
    "                 ██"+usefulMethods.yellow("         █")+"       █████████       █████████         "+usefulMethods.yellow("█")+"    ██\n" +
    "                 ██"+usefulMethods.yellow("         █")+"                                         "+usefulMethods.yellow("█")+"    ██\n" +
    "                 ██"+usefulMethods.yellow("         █                                         █")+"    ██\n" +
    "                 ████████████████████████████████████████████████████████████"
    ;

    String jaws = 
    " _  _______  _   \n" +
    "|  |____   |  |  ████████████████████████████████████████████████████████████\n" +
    "|      /  /   |  ██                                                        ██  " + "\t\t\t\t" + usefulMethods.bold("█▓     Jaws     ▓█") + "\n" +
    "|     /  /    |  ██"+usefulMethods.blue("                       ██████████                       ")+"██\n" +
    "|    /  /     |  ██"+usefulMethods.blue("                     ██████████████                     ")+"██  " + "\t\t\t\tGenre: " + movies.get("Jaws").getGenre() + "\n" +
    "|_  /__/     _|  ██"+usefulMethods.blue("                  ████████████████████                  ")+"██\n" +
    "                 ██"+usefulMethods.blue("                ████████████████████████                ")+"██  " + "\t\t\t\tLanguage: " + movies.get("Jaws").getLanguage() + "\n" +
    "                 ██"+usefulMethods.blue("              █████████          █████████              ")+"██\n" +
    "                 ██"+usefulMethods.blue("            ███    █                █    ███            ")+"██  " + "\t\t\t\tDuration: " + movies.get("Jaws").getDuration() + "\n" +
    "                 ██"+usefulMethods.blue("            █    ██                  ██   █            ")+" ██\n" +
    "                 ██"+usefulMethods.blue("           ██   █                      █   ██           ")+"██  " + "\t\t\t\tRating: " + movies.get("Jaws").getRating() + "/5" + "\n" + 
    "                 ██"+usefulMethods.blue("          ██████                        ██████          ")+"██\n" +
    "                 ██"+usefulMethods.blue("          █████")+usefulMethods.grey("          ██████")+usefulMethods.blue("          █████          ")+"██\n" +
    "                 ██"+usefulMethods.blue("          ████")+usefulMethods.grey("         ██████████")+usefulMethods.blue("         ████          ")+"██\n" +
    "                 ██"+usefulMethods.blue("        ██████")+usefulMethods.grey("      ████████████████")+usefulMethods.blue("      ██████        ")+"██\n"  +
    "                 ██"+usefulMethods.blue("        ███  █")+usefulMethods.grey("     █████        █████")+usefulMethods.blue("     █  ███        ")+"██\n" +
    "                 ██"+usefulMethods.blue("      ████████")+usefulMethods.grey("    ███              ███")+usefulMethods.blue("    ████████")+      "      ██\n"  +
    "                 ██"+usefulMethods.blue("      ███   ██                            ██   ███      ")+"██\n" +
    "                 ██"+usefulMethods.blue("    ██████████                            ██████████    ")+"██\n" +
    "                 ████████████████████████████████████████████████████████████"
    ;

        System.out.println("\033[H\033[2J");
        System.out.println(nowShowing);
        System.out.println(batman);
        System.out.println(jurassic);
        System.out.println(starwars);
        System.out.println(avengers);
        System.out.println(barbie);
        System.out.println(minions);
        System.out.println(jaws);

        
        System.out.print("\nEnter a number to view a movie details. / Enter \"U\" to view your profile. / Enter \"R\" to submit review. / Enter \"L\" to log out.\n\nAction: ");
        String action = CinemaTicketingSystem.scanner.nextLine();

        String[] validActions = {"1", "2", "3", "4", "5", "6", "7", "U", "u","R", "r", "L", "l"};
        for (String validAction : validActions){
            if (validAction.equals(action)){
                actionValidity = true;
            }
        }

        Movie selectedMovie;
        // Map<String, Movie> result = new HashMap<>();

        if(action.equals("1")){
            selectedMovie = movies.get("Batman");
            updateCurrentMovie(currentMovie, selectedMovie);
        }
        else if(action.equals("2")){
            selectedMovie = movies.get("Jurassic Park");
            updateCurrentMovie(currentMovie, selectedMovie);
        }  
        else if(action.equals("3")){
            selectedMovie = movies.get("Starwars");
            updateCurrentMovie(currentMovie, selectedMovie);
        }    
        else if(action.equals("4")){
            selectedMovie = movies.get("Avengers");
            updateCurrentMovie(currentMovie, selectedMovie);
        } 
        else if(action.equals("5")){
            selectedMovie = movies.get("Barbie");
            updateCurrentMovie(currentMovie, selectedMovie);
        } 
        else if(action.equals("6")){
            selectedMovie = movies.get("Minions");
            updateCurrentMovie(currentMovie, selectedMovie);
        } 
        else if(action.equals("7")){
            selectedMovie = movies.get("Jaws");
            updateCurrentMovie(currentMovie, selectedMovie);
        } 


        if (actionValidity == true){
            return action;
        }
        else {
            System.out.println(usefulMethods.red("Invalid action."));
            try {
                // Wait for 2 seconds (2000 milliseconds)
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }      
            return "INVALID";
        }
    }

    public static void updateCurrentMovie(Movie currentMovie, Movie selectedMovie){
        currentMovie.setLogo(selectedMovie.getLogo());
        currentMovie.setName(selectedMovie.getName());
        currentMovie.setDescription(selectedMovie.getDescription());
        currentMovie.setDuration(selectedMovie.getDuration());
        currentMovie.setGenre(selectedMovie.getGenre());
        currentMovie.setLanguage(selectedMovie.getLanguage());
        currentMovie.setRating(selectedMovie.getRating());
        currentMovie.setSales(selectedMovie.getSales());
        currentMovie.setShowtimes(selectedMovie.getShowtimes());
    }

    public static Showtime movieDetailPage (Movie currentMovie){
        System.out.print("\033[H\033[2J");              
        System.out.println(currentMovie.getLogo() + "\n\n" + "█▓ " + currentMovie.getName() + " ▓█" +	 
                            "\n\nDescription: " + currentMovie.getDescription() + 
                            "\n\nDuration: " + currentMovie.getDuration() + 
                            "\n\nGenre: " + currentMovie.getGenre() + 
                            "\n\nLanguage: " + currentMovie.getLanguage());

        System.out.println("\n░█▀▄░█▀█░▀█▀░█▀▀\r\n" + //
                        "░█░█░█▀█░░█░░█▀▀\r\n" + //
                        "░▀▀░░▀░▀░░▀░░▀▀▀: \n");

        LocalDate today = LocalDate.now();          // Get today's date
        DateTimeFormatter format = DateTimeFormatter.ofPattern("MMM dd");       // Format the date to "MMM dd" such as MAR 12
        DayOfWeek day;         
        
        for (int i = 1; i<=3; i++){
            String date = today.format(format).toUpperCase(); 
            day = today.getDayOfWeek();

            System.out.println("\t" + i + ". " + date + " " + "(" + day + ")");

            today = today.plusDays(1);
        }

        today = LocalDate.now();

        String selectedDate;
        boolean valid;
        
        do{
            System.out.print("\nSelect a date (\"e\" to go back): ");

            selectedDate = CinemaTicketingSystem.scanner.nextLine();
            
            if(selectedDate.equals("1")){
                selectedDate = today.toString();
                valid = true;
            }
            else if (selectedDate.equals("2")){
                selectedDate = today.plusDays(1).toString();
                valid = true;
            }
            else if (selectedDate.equals("3")){
                selectedDate = today.plusDays(2).toString();
                valid = true;
            }
            else if(selectedDate.equalsIgnoreCase("E")){
                return null;
            }
            else {
                System.out.println(usefulMethods.red("Please select a valid option."));
                valid = false;
                usefulMethods.waitForSeconds(1);
            }
        }while(!valid);

        System.out.println("\n░█▀█░█░█░█▀█░▀█▀░█░░░█▀█░█▀▄░█░░░█▀▀░░░█▀▀░█░█░█▀█░█░█░▀█▀░▀█▀░█▄█░█▀▀░█▀▀\r\n" + //
                        "░█▀█░▀▄▀░█▀█░░█░░█░░░█▀█░█▀▄░█░░░█▀▀░░░▀▀█░█▀█░█░█░█▄█░░█░░░█░░█░█░█▀▀░▀▀█\r\n" + //
                        "░▀░▀░░▀░░▀░▀░▀▀▀░▀▀▀░▀░▀░▀▀░░▀▀▀░▀▀▀░░░▀▀▀░▀░▀░▀▀▀░▀░▀░░▀░░▀▀▀░▀░▀░▀▀▀░▀▀▀ \n");
        

        int i=1;
        List<Showtime> availableShowtimes = new ArrayList<>();

        // Display all showtimes of that day and of that movie
        for (Showtime showtime : currentMovie.getShowtimes() ){            // Iterate through the selected movie's showtimes list, for each showtime in that list:
            
            if (showtime.getDate().equals(selectedDate)){           // if the showtime's date is the same as the selected date
                    System.out.print("\t" + i + ". ");
                    System.out.println(showtime.getTime());             // Print the time of the showtime
                    availableShowtimes.add(showtime);                   // Add the showtime to the availableShowtimes list
                    i++;
                }
        }

        do{
            System.out.print("\nSelect a showtime (\"e\" to go back): ");

            String selectedShowtime = CinemaTicketingSystem.scanner.nextLine();

           
            if (selectedShowtime.equalsIgnoreCase("E")) {
                return null;
            } 
            else if (selectedShowtime.equalsIgnoreCase("")){
                System.out.println(usefulMethods.red("Please select a valid option."));
                valid = false;
                usefulMethods.waitForSeconds(1);
            }
            else if (Integer.parseInt(selectedShowtime)<=availableShowtimes.size() && Integer.parseInt(selectedShowtime)>0){
                int selectedShowtimeIndex = Integer.parseInt(selectedShowtime) - 1;
                return availableShowtimes.get(selectedShowtimeIndex);     
            }
            else{
                System.out.println(usefulMethods.red("Please select a valid option."));
                valid = false;
                usefulMethods.waitForSeconds(1);
            }
        }while(!valid);
        return null;
    }
}