package adaptor;

public class BankFactory {
    public static BankInterface getBank(String bankName){
        if(bankName.equalsIgnoreCase("ICICIBank")){
            return new IciciBankAdaptor();
        }
        return new HDFCBAnkAdaptor();
    }
}
