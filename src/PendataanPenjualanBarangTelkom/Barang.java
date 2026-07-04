package PendataanPenjualanBarangTelkom;

// Class
public class Barang {

    // Atribut (Encapsulation)
    private String nama;
    private int harga;
    private int garansi;

    // Constructor
    public Barang(String nama, int harga, int garansi) {
        this.nama = nama;
        this.harga = harga;
        this.garansi = garansi;
    }

    // Mutator (Setter)
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setGaransi(int garansi) {
        this.garansi = garansi;
    }

    // Accessor (Getter)
    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getGaransi() {
        return garansi;
    }

    // Method
    public void tampilInfo() {
        System.out.println("Nama Barang : " + nama);
        System.out.println("Harga       : " + harga);
        System.out.println("Garansi     : " + garansi + " Tahun");
    }
}