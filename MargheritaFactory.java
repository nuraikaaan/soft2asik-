public class MargheritaFactory implements PizzaFactory {
    public Pizza createPizza() {
        return new MargheritaPizza();
    }
}