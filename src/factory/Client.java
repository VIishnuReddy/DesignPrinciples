package factory;

import factory.components.button.Button;
import factory.components.button.menu.Menu;

public class Client {
    public static void main(String[] args) {
        Flutter f= new Flutter();
        UIFactory uiFactory = f.getUIFactory("sdfgh");
        Button button = uiFactory.createButton();
        button.showButton();
        Menu menu= uiFactory.createMenu();
        menu.showMenu();
    }
}
