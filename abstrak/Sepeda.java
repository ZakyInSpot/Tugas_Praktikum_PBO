package abstrak;

public class Sepeda extends Kendaraan {
    private boolean isAuto;

    // getter & setter
    public boolean isAuto() {
        return isAuto;
    }
    public void setAuto(boolean isAuto) {
        this.isAuto = isAuto;
    }

    public void jenis() {
        if (isAuto) {
            System.out.println("Sepeda otomatis");
        } else {
            System.out.println("Sepeda kayuh");
        }
    }

    @Override
    public void nyalakan() {
        System.out.println("Sepeda dinyalakan");
    }
}