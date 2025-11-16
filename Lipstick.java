public class Lipstick extends Makeup {
    private String shade;

    public Lipstick(String name, double price, String shade) {
        super(name, price);
        this.shade = shade;
    }

    public String getInfo() {
        return "Lipstick : " + name + " (" + shade + ") - Rp" + price;
    }

    public void applyLipstick() {
        System.out.println("Applying lipstick shade " + shade + "...");
    }
}