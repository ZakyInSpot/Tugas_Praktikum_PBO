package bangunDatar;

public class BangunDatarMain {
    public static void main(String[] args) {
        Kotak kotak = new Kotak(5, 3);
        System.out.println("=== KOTAK ===");
        System.out.println("Luas     : " + kotak.getLuas());
        System.out.println("Keliling : " + kotak.getKeliling());

        Segitiga segitiga = new Segitiga(6, 4);
        System.out.println("=== SEGITIGA ===");
        System.out.println("Luas     : " + segitiga.getLuas());
        System.out.println("Keliling : " + segitiga.getKeliling());
    }
}