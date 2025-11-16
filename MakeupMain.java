import java.util.ArrayList;

public class MakeupMain {
    public static void main(String[] args) {

        ArrayList<Makeup> list = new ArrayList<>();
        list.add(new Lipstick("Matte Velvet", 75000, "Red"));
        list.add(new Foundation("Glow Base", 120000, "Natural"));
        list.add(new Eyeshadow("ColorPop", 95000, 12));

        for (Makeup m : list) {
            showInfo(m);
        }

        System.out.println("\n--- Casting & InstanceOf ---");

        for (Makeup m : list) {
            if (m instanceof Lipstick) {
                Lipstick l = (Lipstick) m;
                l.applyLipstick();
            } else if (m instanceof Foundation) {
                Foundation f = (Foundation) m;
                f.applyFoundation();
            } else if (m instanceof Eyeshadow) {
                Eyeshadow e = (Eyeshadow) m;
                e.applyEyeshadow();
            }
        }
    }

    public static void showInfo(Makeup m) {
        System.out.println(m.getInfo());
    }
}