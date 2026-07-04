
package PendataanPenjualanBarangTelkom;

// Inheritance
public class Elektronik extends Barang {

    // Constructor
    public Elektronik(String nama, int harga, int garansi) {
        super(nama, harga, garansi);
    }

    // Polymorphism (Override)
    @Override
    public void tampilInfo() {

        System.out.println("========================");
        System.out.println("Nama Barang : " + getNama());
        System.out.println("Harga       : " + getHarga());
        System.out.println("Garansi     : " + getGaransi() + " Tahun");
        System.out.println("========================");
    }

}