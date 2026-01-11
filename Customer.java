public class Customer {

    private static int counter = 1000;
    private final int id;
    private final String name;

    public Customer( String name) {
        this.id = ++counter;
        this.name = name;
    }

    public String getName() {
        return name;
    }
}


