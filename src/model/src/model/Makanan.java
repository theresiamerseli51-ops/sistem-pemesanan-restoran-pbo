package model;

public class Makanan extends Menu {
    private String tipeMakanan;

    public Makanan(String kodeMenu, String namaMenu, double harga, String tipeMakanan) {
        super(kodeMenu, namaMenu, harga);
        this.tipeMakanan = tipeMakanan;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " [Makanan: " + tipeMakanan + "]";
    }
}
