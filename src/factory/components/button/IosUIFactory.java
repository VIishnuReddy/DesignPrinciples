package factory.components.button;

import factory.UIFactory;
import factory.components.button.menu.IosMenu;
import factory.components.button.menu.Menu;

public class IosUIFactory implements UIFactory {

    @Override
    public Button createButton() {
        return new IosButton();
    }

    @Override
    public Menu createMenu() {
        return new IosMenu();
    }

}

