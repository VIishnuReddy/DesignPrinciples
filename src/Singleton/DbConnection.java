package Singleton;

public class DbConnection {
     private static DbConnection instance= null;
     String url;
     String dbName;
     String password;

     private DbConnection(){
     }

     public static DbConnection getInstance(){
          if(instance==null){
              instance= new DbConnection();
          }
        return instance;
     }

     public void closeInstance(){
          instance= null;
     }
}


