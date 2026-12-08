package model;

public class Minuman extends Menu {
    private String varianSuhu;

    public Minuman(String kodeMenu, String namaMenu, double harga, String varianSuhu) {
        super(kodeMenu, namaMenu, harga);
        this.varianSuhu = varianSuhu;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " [Minuman: " + varianSuhu + "]";
    }
}
