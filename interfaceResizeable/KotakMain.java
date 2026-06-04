package interfaceResizeable;

public class KotakMain {
    public static void main(String[] args) {
        // a. Buat objek kotak
        Kotak kotak = new Kotak(4, 5);

        // b. Cetak luas & keliling sebelum resize
        System.out.println("=== SEBELUM RESIZE ===");
        System.out.println("Luas     : " + kotak.getLuas());
        System.out.println("Keliling : " + kotak.getKeliling());

        // c. Ubah ukuran 2x
        kotak.resize(2);

        // d. Cetak luas & keliling setelah resize
        System.out.println("=== SETELAH RESIZE 2x ===");
        System.out.println("Luas     : " + kotak.getLuas());
        System.out.println("Keliling : " + kotak.getKeliling());
    }
}