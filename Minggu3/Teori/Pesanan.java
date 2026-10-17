package Minggu3.Teori;


public class Pesanan {

    private String idPesanan;
    private String namaPembeli;
    private String menu;
    private int jumlah;
    private double totalHarga;

    public Pesanan(String idPesanan, String namaPembeli, String menu, int jumlah, double totalHarga) {
        this.idPesanan = idPesanan;
        this.namaPembeli = namaPembeli;
        this.menu = menu;
        this.jumlah = jumlah;
        this.totalHarga = totalHarga;
    }

    public String getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(String idPesanan) {
        this.idPesanan = idPesanan;
    }

    public String getNamaPembeli() {
        return namaPembeli;
    }

    public void setNamaPembeli(String namaPembeli) {
        this.namaPembeli = namaPembeli;
    }

    public String getMenu() {
        return menu;
    }

    public void setMenu(String menu) {
        this.menu = menu;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(double totalHarga) {
        this.totalHarga = totalHarga;
    }
}