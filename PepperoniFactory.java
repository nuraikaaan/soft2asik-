public class PepperoniFactory implements PizzaFactory {
    public Pizza createPizza() {
        return new PepperoniPizza();
    }
}