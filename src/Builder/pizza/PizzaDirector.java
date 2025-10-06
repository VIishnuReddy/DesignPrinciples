package Builder.pizza;

public class PizzaDirector {

    public Pizza vegPizza(){
        return Pizza.getBuilder()
                .setCheese(true)
                .setSize("large")
                .setPepperoni(true)
                .build();
    }

    public Pizza NonVegPizza(){
        return  Pizza.getBuilder()
                .setSize("large")
                .setBacon(true)
                .setPepperoni(false)
                .setCheese(false)
                .build();
    }


}
