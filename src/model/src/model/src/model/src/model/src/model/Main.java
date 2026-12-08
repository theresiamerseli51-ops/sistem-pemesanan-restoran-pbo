package model;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Menu> daftarMenu = new ArrayList<>();
        daftarMenu.add(new Makanan("MK01", "Nasi Goreng", 25000, "Utama"));
        daftarMenu.add(new Makanan("MK02", "Ayam Geprek", 22000, "Utama"));
        daftarMenu.add(new Minuman("MN01", "Es Teh Manis", 6000, "Dingin"));
        daftarMenu.add(new Minuman("MN02", "Kopi Susu", 15000, "Dingin"));

        System.out.println("=== DAFTAR MENU ===");
        for (Menu m : daftarMenu) {
            System.out.println(m.getInfo());
        }
        System.out.println();

        TransaksiPesanan transaksi = new TransaksiPesanan("Theresia", 10);
        transaksi.tambahPesanan(daftarMenu.get(0), 2);
        transaksi.tambahPesanan(daftarMenu.get(2), 2);
        transaksi.tampilkanStruk(70000);
    }
}
