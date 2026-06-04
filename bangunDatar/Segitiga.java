package bangunDatar;

public class Segitiga extends BangunDatar {
    private double alas;
    private double tinggi;

    public Segitiga(double alas, double tinggi) {
        super(3); // segitiga punya 3 sisi
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double getLuas() {
        return 0.5 * alas * tinggi;
    }

    @Override
    public double getKeliling() {
        double sisMiring = Math.sqrt(Math.pow(alas / 2, 2) + Math.pow(tinggi, 2));
        return alas + 2 * sisMiring;
    }

    @Override
    public void draw() {
        System.out.println("Menggambar Segitiga");
    }

    @Override
    public void resize() {
        System.out.println("Resize Segitiga");
    }
}