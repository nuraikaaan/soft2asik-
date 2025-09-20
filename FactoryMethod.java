public class FactoryMethod {
    public static void main(String[] args) {
        PizzaFactory margheritaFactory = new MargheritaFactory();
        Client margheritaClient = new Client(margheritaFactory);
        Pizza margherita = margheritaClient.getPizza();
        margherita.printPizza();


        PizzaFactory pepperoniFactory = new PepperoniFactory();
        Client pepperoniClient = new Client(pepperoniFactory);
        Pizza pepperoni = pepperoniClient.getPizza();
        pepperoni.printPizza();
    }
}