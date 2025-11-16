public class Foundation extends Makeup {
    private String tone;

    public Foundation(String name, double price, String tone) {
        super(name, price);
        this.tone = tone;
    }

    public String getInfo() {
        return "Foundation : " + name + " (Tone : " + tone + ") - Rp" + price;
    }

    public void applyFoundation() {
        System.out.println("Applying foundation tone " + tone + "...");
    }
}