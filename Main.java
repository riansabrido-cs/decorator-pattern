public class Main {
    static void show(Coffee c) {
        System.out.printf("%s -> ₱%.2f%n", c.getDescription(), c.getCost());
    }

    public static void main(String[] args) {
        Coffee plain = new BlackCoffee();
        show(plain);

        Coffee withMilk = new Milk(new BlackCoffee());
        show(withMilk);

        Coffee full = new CaramelSyrup(new Milk(new BlackCoffee()));
        show(full);

        // decorators can wrap in any order / repeat
        Coffee doubleCaramel = new CaramelSyrup(new CaramelSyrup(new BlackCoffee()));
        show(doubleCaramel);
    }
}
