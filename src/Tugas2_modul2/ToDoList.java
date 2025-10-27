package Tugas2_modul2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * * Kelas utama yang merepresentasikan aplikasi ToDoList.
 *  * <p>
 *  * Program ini digunakan untuk mencatat, menampilkan, dan menghapus daftar tugas.
 *  * Setiap tugas disimpan dalam list berbasis
 */
public class ToDoList extends Tugas2_modul2.TaskManager {
    /**
     * Method utama untuk menjalankan program ToDoList.
     * <p>
     * Program ini menampilkan menu interaktif agar pengguna dapat menambah,
     * menghapus, atau menampilkan daftar tugas.
     * </p>
     *
     * @param args
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> daftarTugas = new ArrayList<>();

        while (true) {
            /**
             * menampikan seluruh menu pada program
             */
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah Tugas");
            System.out.println("2. Hapus Tugas");
            System.out.println("3. Lihat Semua Tugas");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) {
                tambahTugas(input, daftarTugas);
            } else if (pilih == 2) {
                hapusTugas(input, daftarTugas);
            } else if (pilih == 3) {
                tampilTugas(daftarTugas);
            } else if (pilih == 4) {
                System.out.println("Keluar...");
                break;
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }

        input.close();
    }

}
