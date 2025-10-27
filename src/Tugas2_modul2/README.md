# 🧾 Program List Daftar Tugas (Latihan Refactoring di IntelliJ IDEA)

## 📘 Deskripsi Program
Program ini merupakan aplikasi sederhana untuk **mengelola daftar tugas** menggunakan bahasa pemrograman **Java**.  
Pengguna dapat menambahkan, menghapus, dan menampilkan daftar tugas yang tersimpan di dalam `ArrayList`.

Tujuan utama pembuatan program ini adalah untuk **melatih penerapan teknik refactoring** menggunakan **IntelliJ IDEA**, agar kode menjadi lebih **rapi, mudah dibaca, dan mudah dikembangkan**.

---

## ⚙️ Fitur Program
1. Menambah tugas baru.
2. Menghapus tugas berdasarkan nomor.
3. Menampilkan semua daftar tugas.
4. Keluar dari aplikasi.

---

## Sebelum Refactoring
Kode awal seluruh logikanya masih berada di satu file (`ToDoList.java`).  
Berikut karakteristiknya:
- Semua proses (input, logika, tampilan menu) ditulis dalam satu `main()` method.
- Nama variabel masih kurang jelas (`t`, `no`, `list`).
- Struktur `if-else` panjang dan berulang.

### Contoh potongan kode sebelum refactor:
```java
if (pilih == 1) {
    System.out.print("Masukkan tugas: ");
    String t = input.nextLine();   // variabel t digunakan untuk menyimpan tugas
    list.add(t);
    System.out.println("Tugas ditambahkan!");
}
