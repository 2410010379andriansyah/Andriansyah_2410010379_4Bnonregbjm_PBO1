# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh sederhana aplikasi pengolahan data mahasiswa menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini digunakan untuk mendata barang yang jual  dengan memasukkan informasi berupa nama barang, harga, dan masa garansi. Setelah data dimasukkan, aplikasi akan menampilkan kembali informasi barang beserta kategori harga, yaitu Barang Mahal atau Barang Murah, berdasarkan harga yang diinputkan.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overloading, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Barang`, `Elektronik`, dan `Mainclas` adalah contoh dari class.

```bash
public class Barang {
    ...
}

public class Elektronik extends Barang {
    ...
}

public class Mainclas {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `data[i] = new Elektronik(nama, harga, garansi);` adalah contoh pembuatan object.

```bash
data[i] = new Elektronik(nama, harga, garansi);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `nama` `harga` `npm` dan `garansi` adalah contoh atribut.

```bash
private String nama;
private int harga;
private int garansi;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Barang` `Elektronik` dan `mainclas`.

```bash
public Barang(String nama, int harga, int garansi) {
        this.nama = nama;
        this.harga = harga;
        this.garansi = garansi;
 }

 public Elektronik(String nama, int harga, int garansi) {
      super(nama, harga, garansi);
 }
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setNama` `setHarga` `setgaransi` adalah contoh method mutator.

```bash
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setGaransi(int garansi) {
        this.garansi = garansi;
    }
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNama`, `getHarga`, `getgaransi` adalah contoh method accessor.

```bash
    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getGaransi() {
        return garansi;
    }
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, atribut `nama` `harga` `garansi` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```bash
private String nama;
private int harga;
private int garansi;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `Elektronik` mewarisi `barang` dengan sintaks `extends`.

```bash
public class Elektronik extends Barang {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan metode-metode dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi, polymorphism bisa berbentuk Overloading ataupun Overriding. Pada kode ini, method `tampilinfo` di `Barang` merupakan overloading method `tampilInfo` dan `tampilInfo` di `Elektronik` merupakan override dari method `tampilInfo` di `Barang`.

```bash
 public void tampilInfo() {
        System.out.println("Nama Barang : " + nama);
        System.out.println("Harga       : " + harga);
        System.out.println("Garansi     : " + garansi + " Tahun");
    }
    @Override
    public void tampilInfo() {

        System.out.println("========================");
        System.out.println("Nama Barang : " + getNama());
        System.out.println("Harga       : " + getHarga());
        System.out.println("Garansi     : " + getGaransi() + " Tahun");
        System.out.println("========================");
    }
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dalam method .

```bash
if (e.getHarga() > 400000) {
System.out.println("Kategori : Barang Mahal");
} else {
System.out.println("Kategori : Barang Murah");
}
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk meminta input dan menampilkan data.

```bash
for (int i = 0; i < jumlah; i++) {
System.out.println("\nBarang ke-" + (i + 1));
System.out.print("Nama Barang : ");
String nama = input.nextLine();
System.out.print("Harga Barang : ");
int harga = input.nextInt();     
System.out.print("Garansi (Tahun) : ");
int garansi = input.nextInt();
input.nextLine();
data[i] = new Elektronik(nama, harga, garansi);
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` untuk menampilkan output.

```bash
Scanner input = new Scanner(System.in);
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `Elektronik[] data = new Elektronik[jumlah];` adalah contoh penggunaan array.

```bash
Elektronik[] data = new Elektronik[jumlah];
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani error.

```bash
try {            
System.out.print("Jumlah Barang yang Dibeli : ");
int jumlah = input.nextInt();
input.nextLine();
} catch (Exception e) {
  system.out.println("Input harus berupa angka!");
}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Andriansyah
NPM: 2410010379
