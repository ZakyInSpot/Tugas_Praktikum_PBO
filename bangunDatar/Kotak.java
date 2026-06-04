package bangunDatar;

public class Kotak extends BangunDatar {
    private double panjang;
    private double lebar;

    public Kotak(double panjang, double lebar) {
        super(4); // kotak punya 4 sisi
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double getLuas() {
        return panjang * lebar;
    }

    @Override
    public double getKeliling() {
        return 2 * (panjang + lebar);
    }

    @Override
    public void draw() {
        System.out.println("Menggambar Kotak");
    }

    @Override
    public void resize() {
        System.out.println("Resize Kotak");
    }
}