package interfaceResizeable;

public abstract class BangunDatar {
    private int jumlahSisi;
    int x, y;

    public BangunDatar(int sisi) {
        jumlahSisi = sisi;
    }

    public void pindahkan(int a, int b) {
        x = a;
        y = b;
    }

    public int getJumlahSisi() {
        return jumlahSisi;
    }

    public abstract void draw();
    public abstract void resize();
    public abstract double getLuas();
    public abstract double getKeliling();
}