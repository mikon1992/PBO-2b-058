/**
 * DRILL 1 - Enkapsulasi + Static + toString   (target 15 menit)
 *
 * Target output:
 *   Menu[Nasi Goreng, Rp20000, tersedia=false]
 *   Menu[Kopi Susu, Rp12000, tersedia=true]
 *   Jumlah menu dibuat: 2
 *
 * Aturan: field WAJIB private, akses hanya lewat method. Jangan buka kunci dulu.
 */
public class Drill1 {
    public static void main(String[] args) {
        Menu m1 = new Menu("Nasi Goreng", 18000);
        Menu m2 = new Menu("Kopi Susu", 12000);

        m1.tandaiHabis();
        m1.setHarga(20000);
        m1.setHarga(-5000);      // harus DITOLAK, harga tetap 20000

        System.out.println(m1);
        System.out.println(m2);
        System.out.println("Jumlah menu dibuat: " + Menu.getJumlahMenu());
    }
}

class Menu {
    private String nama;
    private int harga;
    private boolean tersedia;
    private static int jumlahMenu = 0;
 
    public Menu(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
        this.tersedia = true;
        jumlahMenu++;
    }


    // TODO 3: getNama(), getHarga()
    public String getNama() { return this.nama; }        // ganti isinya
    public int getHarga() { return this.harga; }             // ganti isinya

    // TODO 4: setHarga(int harga) -> hanya ubah kalau harga >= 0
    public void setHarga(int harga) { if (harga >= 0) { this.harga = harga; } }

    // TODO 5: tandaiHabis() -> set tersedia = false
    public void tandaiHabis() { this.tersedia = false; }

    // TODO 6: static getJumlahMenu()
    public static int getJumlahMenu() { return jumlahMenu; }  // ganti isinya

    // TODO 7: @Override toString() -> "Menu[nama, Rpharga, tersedia=...]"
    @Override
    
    public String toString() { return "Menu[" + this.nama + ", Rp" + this.harga + ", tersedia:" + this.tersedia; }
}
