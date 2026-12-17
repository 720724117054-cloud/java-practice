
class Configuration {
    static String appName;
    static String version;
    static int maxSessions;

    static {
        appName = "Student Portal";
        version = "2.0";
        maxSessions = 100;

        System.out.println("Configuration Loaded");
    }

    static void display() {
        System.out.println("Application: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static boolean checkVersion(String v) {
        return version.equals(v);
    }
}

public class ApplicationConfig {
    public static void main(String[] args) {
        Configuration.display();

        System.out.println("Supports version 2.0: "
                + Configuration.checkVersion("2.0"));

        System.out.println("Supports version 3.0: "
                + Configuration.checkVersion("3.0"));
    }
}
