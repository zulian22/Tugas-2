import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    // Array Menu
    static ArrayList<Menu> daftarMenu = new ArrayList<>();

    // Array Pesanan
    static ArrayList<Menu> pesanan = new ArrayList<>();
    static ArrayList<Integer> jumlahPesanan = new ArrayList<>();

    public static void main(String[] args) {

        // Data awal menu
        daftarMenu.add(new Menu("Nasi Goreng", "Makanan", 25000));
        daftarMenu.add(new Menu("Mie Ayam", "Makanan", 20000));
        daftarMenu.add(new Menu("Sate Ayam", "Makanan", 30000));
        daftarMenu.add(new Menu("Ayam Goreng", "Makanan", 28000));

        daftarMenu.add(new Menu("Es Teh", "Minuman", 5000));
        daftarMenu.add(new Menu("Jus Jeruk", "Minuman", 10000));
        daftarMenu.add(new Menu("Kopi", "Minuman", 8000));
        daftarMenu.add(new Menu("Air Mineral", "Minuman", 4000));

        menuUtama();
    }

    // ================= MENU UTAMA =================
    static void menuUtama() {
        int pilih;
        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Pemesanan");
            System.out.println("2. Manajemen Menu");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = input.nextInt();

            switch (pilih) {
                case 1 -> pemesanan();
                case 2 -> manajemenMenu();
            }
        } while (pilih != 0);
    }

    // ================= TAMPILKAN MENU =================
    static void tampilMenu() {
        System.out.println("\n--- DAFTAR MENU ---");

        System.out.println("\nMakanan:");
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i).kategori.equalsIgnoreCase("Makanan")) {
                System.out.println((i + 1) + ". " + daftarMenu.get(i).nama + " - Rp" + daftarMenu.get(i).harga);
            }
        }

        System.out.println("\nMinuman:");
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i).kategori.equalsIgnoreCase("Minuman")) {
                System.out.println((i + 1) + ". " + daftarMenu.get(i).nama + " - Rp" + daftarMenu.get(i).harga);
            }
        }
    }

    // ================= PEMESANAN =================
    static void pemesanan() {
        pesanan.clear();
        jumlahPesanan.clear();

        tampilMenu();

        while (true) {
            System.out.print("Masukkan nomor menu (atau 0 untuk selesai): ");
            int index = input.nextInt() - 1;

            if (index == -1)
                break;

            if (index < 0 || index >= daftarMenu.size()) {
                System.out.println("Menu tidak valid!");
                continue;
            }

            System.out.print("Jumlah: ");
            int jumlah = input.nextInt();

            pesanan.add(daftarMenu.get(index));
            jumlahPesanan.add(jumlah);
        }

        hitungTotal();
    }

    // ================= HITUNG TOTAL =================
    static void hitungTotal() {
        double total = 0;
        double totalMinuman = 0;

        for (int i = 0; i < pesanan.size(); i++) {
            double subtotal = pesanan.get(i).harga * jumlahPesanan.get(i);
            total += subtotal;

            if (pesanan.get(i).kategori.equalsIgnoreCase("Minuman")) {
                totalMinuman += subtotal;
            }
        }

        // Diskon
        double diskon = 0;
        if (total > 100000) {
            diskon = total * 0.10;
        }

        // Promo minuman (beli 1 gratis 1)
        double promoMinuman = 0;
        if (total > 50000) {
            promoMinuman = totalMinuman * 0.50;
        }

        double pajak = (total - diskon - promoMinuman) * 0.10;
        double service = 20000;

        double totalAkhir = total - diskon - promoMinuman + pajak + service;

        cetakStruk(total, diskon, promoMinuman, pajak, service, totalAkhir);
    }
    // ================= CETAK STRUK =================
    static void cetakStruk(double total, double diskon, double promoMinuman,
            double pajak, double service, double totalAkhir) {

        System.out.println("\n=== STRUK PEMBAYARAN ===");

        for (int i = 0; i < pesanan.size(); i++) {
            double subtotal = pesanan.get(i).harga * jumlahPesanan.get(i);
            System.out.println(pesanan.get(i).nama + " x" + jumlahPesanan.get(i)
                    + " = Rp" + subtotal);
        }

        System.out.println("Total: Rp" + total);
        System.out.println("Diskon: Rp" + diskon);
        System.out.println("Promo Minuman: Rp" + promoMinuman);
        System.out.println("Pajak (10%): Rp" + pajak);
        System.out.println("Service: Rp" + service);
        System.out.println("TOTAL BAYAR: Rp" + totalAkhir);
    }

    // ================= MANAJEMEN MENU =================
    static void manajemenMenu() {
        int pilih;
        do {
            System.out.println("\n=== MANAJEMEN MENU ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Ubah Harga");
            System.out.println("3. Hapus Menu");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1 -> tambahMenu();
                case 2 -> ubahMenu();
                case 3 -> hapusMenu();
            }
        } while (pilih != 0);
    }

    // ================= TAMBAH MENU =================
    static void tambahMenu() {
        System.out.print("Nama menu: ");
        String nama = input.nextLine();
        System.out.print("Kategori (Makanan/Minuman): ");
        String kategori = input.nextLine();
        System.out.print("Harga: ");
        double harga = input.nextDouble();

        daftarMenu.add(new Menu(nama, kategori, harga));
        System.out.println("Menu berhasil ditambahkan!");
    }

    // ================= UBAH MENU =================
    static void ubahMenu() {
        tampilMenu();
        System.out.print("Pilih nomor menu: ");
        int index = input.nextInt() - 1;

        if (index >= 0 && index < daftarMenu.size()) {
            System.out.print("Yakin ubah? (Ya/Tidak): ");
            String konfirmasi = input.next();

            if (konfirmasi.equalsIgnoreCase("Ya")) {
                System.out.print("Harga baru: ");
                double hargaBaru = input.nextDouble();
                daftarMenu.get(index).harga = hargaBaru;
                System.out.println("Harga berhasil diubah!");
            }
        }
    }

    // ================= HAPUS MENU =================
    static void hapusMenu() {
        tampilMenu();
        System.out.print("Pilih nomor menu: ");
        int index = input.nextInt() - 1;

        if (index >= 0 && index < daftarMenu.size()) {
            System.out.print("Yakin hapus? (Ya/Tidak): ");
            String konfirmasi = input.next();

            if (konfirmasi.equalsIgnoreCase("Ya")) {
                daftarMenu.remove(index);
                System.out.println("Menu berhasil dihapus!");
            }
        }
    }
}