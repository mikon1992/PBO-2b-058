package Minggu2;

class Pasien {

    private String id;
    private String nama;
    private int umur;
    private String gejala;
    private boolean rawatInap;

    public Pasien(String id, String nama, int umur, String gejala, boolean rawatInap) {
        this.id = id;
        this.nama = nama;
        this.umur = umur;
        this.gejala = gejala;
        this.rawatInap = rawatInap;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getGejala() {
        return gejala;
    }

    public boolean isRawatInap() {
        return rawatInap;
    }
}