public abstract class Animal {
    private String nama;
    private String asal;
    private int jumlahKaki;

    //setting nilai awal atribut
    public Animal(String nama, String asal, int jumlahKaki) {
        this.nama = nama;
        this.asal = asal;
        this.jumlahKaki = jumlahKaki;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getAsal() {
        return asal;
    }

    public int getJumlahKaki() {
        return jumlahKaki;
    }

    // wajib diimplementasikan subclass
    public abstract void toShout();

    // Method bukan abstract (fully implemented)
    public void toEat() {
        System.out.println("like to eat");
    }
}
