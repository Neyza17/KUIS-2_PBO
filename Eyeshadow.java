public class Eyeshadow extends Makeup {
    private int paletteSize;

    public Eyeshadow(String name, double price, int paletteSize) {
        super(name, price);
        this.paletteSize = paletteSize;
    }

    public String getInfo() {
        return "Eyeshadow : " + name + " (" + paletteSize + " colors) - Rp" + price;
    }

    public void applyEyeshadow() {
        System.out.println("Applying eyeshadow with " + paletteSize + " shades...");
    }
}