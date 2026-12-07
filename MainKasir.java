import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class MainKasir{
    // Helper untuk membaca input angka bulat yang valid dan > 0
    private static int BacaAngkaPositif(Scanner scanner, String label) {
        while (true) {
            System.out.print(label + ": ");
            String input = scanner.nextLine().trim();
            try{
                int angka = Integer.parseInt(input);
                if (angka <= 0) {
                    System.out.println("Input harus berupa angka bulat lebih dari 0. Silakan coba lagi.");
                } else {
                    return angka;
                }
            }catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Masukkan angka bulat saja.");
            }

        }
    }
    
    // Helper untuk membaca uang bayar (>= total belanja)
    private static int bacaUangBayar(Scanner scanner, int totalBelanja) {
        while (true){
            int bayar = BacaAngkaPositif(scanner, "Masukkan uang bayar (Rp): ");
            if (bayar < totalBelanja) {
                System.out.println("Uang bayar tidak cukup! Total belanja: Rp" + totalBelanja + ".");
            } else {
                return bayar;
            }
        }
    }

    // Menyimpan struk menggunakan try-with-resources
    private static void simpanStruk(String isiStruk, String namaFile) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            writer.write(isiStruk);
            System.out.println("Struk berhasil disimpan ke file: " + namaFile);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menyimpan struk: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       
        // Daftar produk contoh
        Produk[] daftarProduk = {
            new Produk("Kopi Hitam", 10000, 5),
            new Produk("Roti Bakar", 15000, 3),
            new Produk("Air Mineral", 5000, 10)
        };

        System.out.println("=== DAFTAR PRODUK ===");
        for (int i = 0; i < daftarProduk.length; i++) {
            Produk p = daftarProduk[i];
            System.out.println((i + 1) + ". " + p.getNama() + " - Rp" + p.getHarga() + " (Stok: " + p.getStok() + ")");
        }

        int pilihan;
        while (true) {
            pilihan = BacaAngkaPositif(scanner, "Pilih nomor produk: ");
            if (pilihan >= 1 && pilihan <= daftarProduk.length) {
                break;
            }
            System.out.println("Nomor Produk tidak ada di daftar.");
        }

        Produk produkDipilih = daftarProduk[pilihan - 1];
        int jumlahBeli = BacaAngkaPositif(scanner, "Masukkan jumlah beli: ");

        try {
            produkDipilih.kurangiStok(jumlahBeli);
        } catch (StokHabisException e) {
            System.out.println("Transaksi gagal: " + e.getMessage());
            scanner.close();
            return;
        }

        int totalHarga = produkDipilih.getHarga() * jumlahBeli;
        System.out.println("Total yang harus dibayar: Rp" + totalHarga);

        int uangBayar = bacaUangBayar(scanner, totalHarga);
        int kembalian = uangBayar - totalHarga;

        String struk =
            "=== STRUK BELANJA ===\n" +
            "Produk: " + produkDipilih.getNama() + "\n" +
            "Jumlah: " + jumlahBeli + "\n" +
            "Total: Rp" + totalHarga + "\n" +
            "Bayar: Rp" + uangBayar + "\n" +
            "Kembalian: Rp" + kembalian + "\n" +
            "Sisa Stok: " + produkDipilih.getStok() + "\n" +
            "=====================\n";

        System.out.println("\n" + struk);
        simpanStruk(struk, "struk_transaksi.txt");

        scanner.close();
    }
}
