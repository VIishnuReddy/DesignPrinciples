package factory;

import factory.components.button.Button;
import factory.components.button.menu.Menu;


public interface UIFactory {
    Button createButton();
    Menu createMenu();

}
