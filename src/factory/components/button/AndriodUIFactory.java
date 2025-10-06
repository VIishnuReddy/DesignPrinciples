package factory.components.button;

import factory.UIFactory;
import factory.components.button.menu.AndriodMenu;
import factory.components.button.menu.Menu;

public class AndriodUIFactory implements UIFactory {


    @Override
    public Button createButton() {
        return new AndriodButton();
    }

    @Override
    public Menu createMenu() {
        return new AndriodMenu();
    }
}
