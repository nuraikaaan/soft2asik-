public class Client {
    private final Pizza pizza;

    public Client(PizzaFactory factory) {
        pizza = factory.createPizza();
    }

    public Pizza getPizza() {
        return pizza;
    }
}