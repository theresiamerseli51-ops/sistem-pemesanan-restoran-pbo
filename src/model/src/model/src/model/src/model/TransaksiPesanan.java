package model;

import java.util.ArrayList;
import java.util.List;

public class TransaksiPesanan {
    private String namaPelanggan;
    private List<ItemPesanan> daftarPesanan;
    private double diskonPersen;

    public TransaksiPesanan(String namaPelanggan, double diskonPersen) {
        this.namaPelanggan = namaPelanggan;
        this.diskonPersen = diskonPersen;
        this.daftarPesanan = new ArrayList<>();
    }

    public void tambahPesanan(Menu menu, int jumlah) {
        daftarPesanan.add(new ItemPesanan(menu, jumlah));
    }

    public double hitungTotalAwal() {
        double total = 0;
        for (ItemPesanan item : daftarPesanan) {
            total += item.hitungSubtotal();
        }
        return total;
    }

    public double hitungTotalAkhir() {
        double awal = hitungTotalAwal();
        return awal - (awal * (diskonPersen / 100.0));
    }

    public void tampilkanStruk(double uangBayar) {
        System.out.println("=== STRUK PESANAN RESTORAN ===");
        System.out.println("Pelanggan : " + namaPelanggan);
        for (ItemPesanan item : daftarPesanan) {
            System.out.println("- " + item.getMenu().getNamaMenu()
                    + " x" + item.getJumlah()
                    + " = Rp " + item.hitungSubtotal());
        }
        System.out.println("Subtotal  : Rp " + hitungTotalAwal());
        System.out.println("Diskon    : " + diskonPersen + "%");
        System.out.println("Total Bayar: Rp " + hitungTotalAkhir());
        System.out.println("Uang Bayar: Rp " + uangBayar);
        System.out.println("Kembalian : Rp " + (uangBayar - hitungTotalAkhir()));
    }
}
