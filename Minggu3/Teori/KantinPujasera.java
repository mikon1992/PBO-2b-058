package Minggu3.Teori;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KantinPujasera {
    
    private static final String FILE_NAME = "Minggu3/Teori/pesanan.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean jalan = true;

        while (jalan) {
            System.out.println("\n=== KANTIN PUJASERA POLBAN ===");
            System.out.println("1. Tampilkan Daftar Pesanan");
            System.out.println("2. Input Pesanan Baru");
            System.out.println("3. Hapus Pesanan (Selesai/Batal)");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            
            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    tampilkanFile();
                    break;
                case "2":
                    inputFile(scanner);
                    break;
                case "3":
                    deleteData(scanner);
                    break;
                case "4":
                    jalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        scanner.close();
    }

    private static void tampilkanFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("File tidak ditemukan.");
            return;
        }

        try (Reader reader = new FileReader(file)) {
            Type listType = new TypeToken<List<Pesanan>>(){}.getType();
            List<Pesanan> daftarPesanan = gson.fromJson(reader, listType);

            if (daftarPesanan == null || daftarPesanan.isEmpty()) {
                System.out.println("Data pesanan kosong.");
                return;
            }

            System.out.println("\n=== DATA PESANAN ===");
            for (Pesanan p : daftarPesanan) {
                System.out.println("ID Pesanan   : " + p.getIdPesanan());
                System.out.println("Nama Pembeli : " + p.getNamaPembeli());
                System.out.println("Menu         : " + p.getMenu());
                System.out.println("Jumlah       : " + p.getJumlah());
                System.out.println("Total Harga  : Rp " + p.getTotalHarga());
                System.out.println("\n");
            }
        } catch (Exception e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }
    }

    private static void inputFile(Scanner scanner) {
        List<Pesanan> daftarPesanan = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (file.exists()) {
            try (Reader reader = new FileReader(file)) {
                Type listType = new TypeToken<List<Pesanan>>(){}.getType();
                List<Pesanan> dataLama = gson.fromJson(reader, listType);
                if (dataLama != null) {
                    daftarPesanan.addAll(dataLama);
                }
            } catch (Exception e) {
                System.out.println("Gagal membaca data lama.");
            }
        }

        System.out.println("\n=== INPUT PESANAN BARU ===");
        System.out.print("ID Pesanan   : ");
        String idPesanan = scanner.nextLine();
        
        System.out.print("Nama Pembeli : ");
        String namaPembeli = scanner.nextLine();
        
        System.out.print("Menu Makanan : ");
        String menu = scanner.nextLine();
        
        System.out.print("Jumlah       : ");
        int jumlah = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Total Harga  : ");
        double totalHarga = Double.parseDouble(scanner.nextLine());

        Pesanan pesananBaru = new Pesanan(idPesanan, namaPembeli, menu, jumlah, totalHarga);
        daftarPesanan.add(pesananBaru);

        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            gson.toJson(daftarPesanan, writer);
            System.out.println("Data berhasil ditambahkan ke file pesanan.json!");
        } catch (Exception e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }
    }

    private static void deleteData(Scanner scanner) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("File tidak ditemukan.");
            return;
        }

        try (Reader reader = new FileReader(file)) {
            Type listType = new TypeToken<List<Pesanan>>(){}.getType();
            List<Pesanan> daftarPesanan = gson.fromJson(reader, listType);

            if (daftarPesanan == null || daftarPesanan.isEmpty()) {
                System.out.println("Data pesanan kosong.");
                return;
            }

            System.out.print("\nMasukkan ID Pesanan yang ingin dihapus: ");
            String targetId = scanner.nextLine();
            boolean ditemukan = false;

            for (int i = 0; i < daftarPesanan.size(); i++) {
                if (daftarPesanan.get(i).getIdPesanan().equalsIgnoreCase(targetId)) {
                    daftarPesanan.remove(i);
                    ditemukan = true;
                    break;
                }
            }

            if (ditemukan) {
                try (FileWriter writer = new FileWriter(FILE_NAME)) {
                    gson.toJson(daftarPesanan, writer);
                    System.out.println("Pesanan dengan ID " + targetId + " berhasil dihapus!");
                }
            } else {
                System.out.println("Pesanan dengan ID " + targetId + " tidak ditemukan.");
            }

        } catch (Exception e) {
            System.out.println("Gagal memproses file: " + e.getMessage());
        }
    }
}