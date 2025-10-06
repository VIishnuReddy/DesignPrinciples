package Singleton.logger;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    private static class LogHolder{
        private static Logger instance= new Logger();
        private static final String LOG_FILE = "app.log";
    }
    // creating a single ton static instance

    private Timestamp timestamp;
    private String logMessage;
    private String logLevel;

    //private constructor
    private Logger(){

    }
    //global access point
    public static Logger getInstance(){
      return LogHolder.instance;
    }


    //log methods
   public void getLogDetails(String logLevel,String logMessage){
       String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
       String logLine = timestamp + " [" + Thread.currentThread().getName() + "] [" + logLevel + "] " + logMessage;

       // print to console
       System.out.println(logLine);

       // also write to file
       try (PrintWriter writer = new PrintWriter(new FileWriter(LogHolder.LOG_FILE, true))) {
           writer.println(logLine);
       } catch (IOException e) {
           System.err.println("Error writing log: " + e.getMessage());
       }
   }
    }


