public abstract class Makeup {
    protected String name;
    protected double price;

    public Makeup(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getInfo() {
        return name + " - Rp" + price;
    }
}