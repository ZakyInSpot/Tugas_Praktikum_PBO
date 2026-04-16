import java.util.TreeSet;

public class LatihancollectionNo1 {
    public static void main(String[] args) {
        
        // Membuat TreeSet (otomatis hapus duplikat & urut abjad)
        TreeSet<String> daftarBuku = new TreeSet<>();
        
        // Menambahkan buku (ada duplikat: Laskar Pelangi & Perahu Kertas)
        daftarBuku.add("Dilan 1990");
        daftarBuku.add("Laskar Pelangi");
        daftarBuku.add("Mahaguru");
        daftarBuku.add("Mengejar Matahari");
        daftarBuku.add("Dilan 1991");
        daftarBuku.add("Milea");
        daftarBuku.add("Perahu Kertas");
        daftarBuku.add("Laskar Pelangi");   // duplikat
        daftarBuku.add("Perahu Kertas");    // duplikat
        
        // Menampilkan menggunakan iteration
        System.out.println("Daftar Buku:");
        int nomor = 1;
        for (String buku : daftarBuku) {
            System.out.println(nomor + ". " + buku);
            nomor++;
        }
    }
}