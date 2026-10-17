package id.ac.polban.service;

import id.ac.polban.model.Pasien;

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

public class RumahSakit {
    private static final String FILE_NAME = "pasien.json"; 
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean jalan = true;

        while (jalan) {
            System.out.println("\n=== MENU RUMAH SAKIT ===");
            System.out.println("1. Tampilkan File");
            System.out.println("2. Input File");
            System.out.println("3. Delete Data");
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
            Type listType = new TypeToken<List<Pasien>>(){}.getType();
            List<Pasien> daftarPasien = gson.fromJson(reader, listType);

            if (daftarPasien == null || daftarPasien.isEmpty()) {
                System.out.println("Data pasien kosong.");
                return;
            }

            System.out.println("\n=== DATA PASIEN ===");
            for (Pasien p : daftarPasien) {
                System.out.println("ID Pasien  : " + p.getId());
                System.out.println("Nama       : " + p.getNama());
                System.out.println("Umur       : " + p.getUmur() + " tahun");
                System.out.println("Gejala     : " + p.getGejala());
                System.out.println("Rawat Inap : " + (p.isRawatInap() ? "Ya" : "Tidak"));
                System.out.println("--------------------------------");
            }
        } catch (Exception e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }
    }

    private static void inputFile(Scanner scanner) {
        List<Pasien> daftarPasien = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (file.exists()) {
            try (Reader reader = new FileReader(file)) {
                Type listType = new TypeToken<List<Pasien>>(){}.getType();
                List<Pasien> dataLama = gson.fromJson(reader, listType);
                if (dataLama != null) {
                    daftarPasien.addAll(dataLama);
                }
            } catch (Exception e) {
                System.out.println("Gagal membaca data lama.");
            }
        }

        System.out.println("\n=== INPUT DATA BARU ===");
        System.out.print("ID Pasien  : ");
        String id = scanner.nextLine();
        
        System.out.print("Nama       : ");
        String nama = scanner.nextLine();
        
        System.out.print("Umur       : ");
        int umur = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Gejala     : ");
        String gejala = scanner.nextLine();
        
        System.out.print("Rawat Inap (true/false): ");
        boolean rawatInap = Boolean.parseBoolean(scanner.nextLine());

        Pasien pasienBaru = new Pasien(id, nama, umur, gejala, rawatInap);
        daftarPasien.add(pasienBaru);

        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            gson.toJson(daftarPasien, writer);
            System.out.println("Data berhasil ditambahkan ke file pasien.json!");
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
            Type listType = new TypeToken<List<Pasien>>(){}.getType();
            List<Pasien> daftarPasien = gson.fromJson(reader, listType);

            if (daftarPasien == null || daftarPasien.isEmpty()) {
                System.out.println("Data pasien kosong.");
                return;
            }

            System.out.print("\nMasukkan ID Pasien yang ingin dihapus: ");
            String targetId = scanner.nextLine();
            boolean ditemukan = false;

            for (int i = 0; i < daftarPasien.size(); i++) {
                if (daftarPasien.get(i).getId().equalsIgnoreCase(targetId)) {
                    daftarPasien.remove(i);
                    ditemukan = true;
                    break;
                }
            }

            if (ditemukan) {
                try (FileWriter writer = new FileWriter(FILE_NAME)) {
                    gson.toJson(daftarPasien, writer);
                    System.out.println("Data dengan ID " + targetId + " berhasil dihapus!");
                }
            } else {
                System.out.println("Data dengan ID " + targetId + " tidak ditemukan.");
            }

        } catch (Exception e) {
            System.out.println("Gagal memproses file: " + e.getMessage());
        }
    }
}