package PinjamBuku;

import java.util.Scanner;

public class MainPinjamBuku {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Aplikasi Peminjaman Buku");
        System.out.println("=========================\n");

        System.out.print("Masukkan NIM   : ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        System.out.println("\nMau pinjam berapa buku nih? ");
        System.out.print("Jumlah: ");
        int jumlah = input.nextInt();
        input.nextLine();

        for (int i = 1; i <= jumlah; i++) {
            System.out.println("\nBuku ke " + i);
            System.out.print("ISBN  : ");
            String isbn = input.nextLine();

            System.out.print("Judul : ");
            String judul = input.nextLine();

            Buku buku = new Buku(isbn, judul);
            mhs.pinjam(buku);
        }

        System.out.println("\n====================================================");
        System.out.println("NIM   : " + mhs.getNim());
        System.out.println("Nama  : " + mhs.getNama());
        System.out.println("----------------------------------------------------");
        System.out.println("| No |       ISBN       |          Judul         |");
        System.out.println("----------------------------------------------------");

        int no = 1;
        for (Buku b : mhs.getDaftarPinjaman()) {
            System.out.printf("| %-2d | %-16s | %-22s |\n",
                    no, b.getIsbn(), b.getJudul());
            no++;
        }

        System.out.println("----------------------------------------------------");
    }
}
