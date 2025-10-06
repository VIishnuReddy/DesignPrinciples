package prototype.configurations;

public class Client {
    public static void main(String[] args) {

        Configuration Configuration = new Configuration("black",true,"English",false,32,"sans",ConfigurationType.BASIC).cloneObject();
        ConfigurationRegistryImpl configurationRegistryimpl= new ConfigurationRegistryImpl();
        configurationRegistryimpl.addPrototype(Configuration);
        Configuration ConfigurationA = new Configuration("black",true,"English",false,32,"sans",ConfigurationType.ADVANCED).cloneObject();
        configurationRegistryimpl.addPrototype(ConfigurationA);
        System.out.print("Debug");

    }
}
