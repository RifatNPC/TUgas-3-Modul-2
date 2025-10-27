class Pemesanan {
    private Ticket tiket;
    private int jumlah;

    public Pemesanan(Ticket tiket, int jumlah) {
        this.tiket = tiket;
        this.jumlah = jumlah;
    }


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