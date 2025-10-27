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