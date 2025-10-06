package Singleton.logger;

import java.sql.Timestamp;

public class Client {
    public static void main(String[] args) {
        Logger logger1= Logger.getInstance();
        Logger logger2=Logger.getInstance();

        logger1.getLogDetails("Error", "Invalid access");
        logger2.getLogDetails("Warning", "Too many requests in last 5 mins");
        System.out.println("Debug");
    }
}
