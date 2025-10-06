package factory;

import factory.components.button.AndriodUIFactory;
import factory.components.button.IosUIFactory;

public class Flutter {

    void refresh(){
        System.out.println("refreshed from flutter");
    }

    void setTheme(){
        System.out.println("Theme set by Flutter");
    }

    public UIFactory getUIFactory(String platform){
        if(platform.equalsIgnoreCase("Ios")){
            return new IosUIFactory();
        } else{
            return new AndriodUIFactory();
        }
    }
}
