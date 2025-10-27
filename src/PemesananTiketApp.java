import java.util.Scanner;

class Ticket {
    private String jenisTiket;
    private double harga;

    public Ticket(String jenisTiket, double harga) {
        this.jenisTiket = jenisTiket;
        this.harga = harga;
    }

    public String getJenisTiket() {
        return jenisTiket;
    }

    public double getHarga() {
        return harga;
    }
}

class Pemesanan {
    private Ticket tiket;
    private int jumlah;

    public Pemesanan(Ticket tiket, int jumlah) {
        this.tiket = tiket;
        this.jumlah = jumlah;
    }

    // 🧮 Rumus perhitungan total (bisa dijadikan Custom Live Template)
    public double hitungTotal() {
        double total = tiket.getHarga() * jumlah;
        return total;
    }

    public void tampilkanNota() {
        System.out.println("===== NOTA PEMESANAN TIKET =====");
        System.out.println("Jenis Tiket : " + tiket.getJenisTiket());
        System.out.println("Harga Satuan: Rp " + tiket.getHarga());
        System.out.println("Jumlah Tiket: " + jumlah);
        System.out.println("---------------------------------");
        System.out.println("Total Bayar : Rp " + hitungTotal());
    }
}

public class PemesananTiketApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Daftar tiket
        Ticket[] daftarTiket = {
                new Ticket("Tiket Bioskop", 50000),
                new Ticket("Tiket Konser", 150000),
                new Ticket("Tiket Kereta", 80000),
                new Ticket("Tiket Pesawat", 450000)
        };

        System.out.println("=== SISTEM PEMESANAN TIKET ===");
        System.out.println("Pilih jenis tiket:");
        for (int i = 0; i < daftarTiket.length; i++) {
            System.out.println((i + 1) + ". " + daftarTiket[i].getJenisTiket() + " - Rp " + daftarTiket[i].getHarga());
        }

        System.out.print("Masukkan pilihan (1-" + daftarTiket.length + "): ");
        int pilihan = input.nextInt();

        if (pilihan < 1 || pilihan > daftarTiket.length) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        System.out.print("Masukkan jumlah tiket: ");
        int jumlah = input.nextInt();

        // Membuat objek pemesanan
        Pemesanan pesanan = new Pemesanan(daftarTiket[pilihan - 1], jumlah);

        // Menampilkan nota
        pesanan.tampilkanNota();

        input.close();
    }
}
