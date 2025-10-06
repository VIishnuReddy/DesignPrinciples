package adaptor;

public class Client {
    public static void main(String[] args) {
        BankInterface icici=  BankFactory.getBank("ICICIBank");
        BankInterface  hdfc= BankFactory.getBank("HdfcBank");
        icici.register("0001");
        icici.register("0002");
        icici.register("0003");
        hdfc.register("20001");
        hdfc.register("20002");
        hdfc.register("20003");
        hdfc.sendMoney("20002","20001",3000);
        icici.sendMoney("0003","0002",2000);
        System.out.println("debug");
    }
}
