package abstrak;

public class SepedaMain {
    public static void main(String[] args) {
        Sepeda sepeda1 = new Sepeda();
        sepeda1.setAuto(true);
        sepeda1.jenis();

        Sepeda sepeda2 = new Sepeda();
        sepeda2.setAuto(false);
        sepeda2.jenis();
    }
}