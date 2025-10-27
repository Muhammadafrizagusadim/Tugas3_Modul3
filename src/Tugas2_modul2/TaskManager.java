package Tugas2_modul2;

import java.util.ArrayList;
import java.util.Scanner;
/**
 * Kelas ini berfungsi untuk mengelola daftar tugas.
 * Kelas ini menyimpan list tugas dan menyediakan method untuk menambah,
 * menampilkan, dan menghapus tugas dari daftar.
 *
 */
public class TaskManager {
    /**
     * Menampilkan daftar tugas.
     * @param daftarTugas
     */
    protected static void tampilTugas(ArrayList<String> daftarTugas) {
        System.out.println("=== Daftar Tugas ===");
        for (int i = 0; i < daftarTugas.size(); i++) {
            System.out.println((i + 1) + ". " + daftarTugas.get(i));
        }
    }

    /**
     * menghapus dafrtar tugas.
     * @param input
     * @param daftarTugas
     */
    protected static void hapusTugas(Scanner input, ArrayList<String> daftarTugas) {
        System.out.print("Masukkan nomor tugas yang akan dihapus: ");
        int nomorTugas = input.nextInt();//perubahan nama
        input.nextLine();
        daftarTugas.remove(nomorTugas - 1);
        System.out.println("Tugas dihapus!");
    }

    /**
     * menambahkan daftar tugas.
     * @param input
     * @param daftarTugas
     */
    protected static void tambahTugas(Scanner input, ArrayList<String> daftarTugas) {
        System.out.print("Masukkan tugas: ");
        String tugasBaru = input.nextLine();//perubahan nama
        daftarTugas.add(tugasBaru);
        System.out.println("Tugas ditambahkan!");
    }
}
