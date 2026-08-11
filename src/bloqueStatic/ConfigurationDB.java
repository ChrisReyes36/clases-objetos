package bloqueStatic;

public class ConfigurationDB {
    private static final String URL;
    private static final String USER;

    static {
        URL = "jdbc:mysql://localhost:3306/mi_db";
        USER = "admin";
        System.out.println("Connecting to database...");
    }

    public static void main(String[] args) {
        System.out.println(URL);
        System.out.println(USER);
    }
}
