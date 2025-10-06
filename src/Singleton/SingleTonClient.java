package Singleton;

public class SingleTonClient {

    public static void main( String[] Args){
        DbConnection bd1= DbConnection.getInstance();
        DbConnection bd2= DbConnection.getInstance();
        bd1.closeInstance();
        DbConnection bd3= DbConnection.getInstance();
                System.out.println("Debug");
        System.out.print(bd1+" "+bd2);
    }
}
