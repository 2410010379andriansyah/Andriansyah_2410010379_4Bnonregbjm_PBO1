package PendataanPenjualanBarangTelkom;

import java.util.Scanner;

// Class utama
public class Mainclas {

    public static void main(String[] args) {

        // IO Sederhana (Scanner)
        Scanner input = new Scanner(System.in);

        // Error Handling
        try {

            
            System.out.print("Jumlah Barang yang Dibeli : ");
            int jumlah = input.nextInt();
            input.nextLine();

            // Array 
            Elektronik[] data = new Elektronik[jumlah];

            // Perulangan 
            for (int i = 0; i < jumlah; i++) {

                System.out.println("\nBarang ke-" + (i + 1));
                System.out.print("Nama Barang : ");
                String nama = input.nextLine();
                System.out.print("Harga Barang : ");
                int harga = input.nextInt();     
                System.out.print("Garansi (Tahun) : ");
                int garansi = input.nextInt();
                input.nextLine();

                // Object
                data[i] = new Elektronik(nama, harga, garansi);
            }

            System.out.println("\n========== DATA BARANG ==========");

            // Perulangan untuk menampilkan data
            for (Elektronik e : data) {

                // Polymorphism (Method Override)
                e.tampilInfo();

                // Seleksi (if-else)
                if (e.getHarga() > 400000) {
                    System.out.println("Kategori : Barang Mahal");
                } else {
                    System.out.println("Kategori : Barang Murah");
                }

                System.out.println();
            }

        } catch (Exception e) {

            // Menangani kesalahan input
            System.out.println("Input harus berupa angka!");
        }

    }

}