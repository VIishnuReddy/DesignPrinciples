package Builder.pizza;

public class Client {
    public static void main(String[] args) {
       PizzaDirector pizzaDirector = new PizzaDirector();
       Pizza vegPizza=pizzaDirector.vegPizza();
     Pizza nonVegPizza=  pizzaDirector.NonVegPizza();
        System.out.println("debug");
    }
}
