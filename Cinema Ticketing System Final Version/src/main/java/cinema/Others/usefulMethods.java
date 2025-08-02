package cinema.Others;

public class usefulMethods {
    public static void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static String red(String message){
        return "\033[31m" + message + "\033[0m";
    }

    public static String brown(String message){
        return "\033[38;5;137m" + message + "\033[0m";
    }

    public static String yellow(String message){
        return "\033[33m" + message + "\033[0m";
    }

    public static String blue(String message){
        return "\033[34m" + message + "\033[0m";
    }

    public static String darkBlue(String message){
        return "\033[38;2;0;0;60m" + message + "\033[0m";
    }

    public static String green(String message){
        return "\033[32m" + message + "\033[0m";
    }

    public static String pink(String message){
        return "\033[38;2;255;105;180m" + message + "\033[0m";
    }

    public static String grey(String message){
        return "\033[38;2;192;192;192m" + message + "\033[0m";
    }
    
    public static String bold(String message){
        return "\033[1m" + message + "\033[0m";
    }
}