package framework;

public final class Config {
    private Config() {
    }

    public static long timeout() {
        return 20;
    }

    public static boolean clickViaJs() {
        return true;
    }

    public static String pageLoadStrategy() {
        return "eager";
    }

    public static String baseUrl() {
        return System.getProperty("base.url", "https://trello.com/");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }
}