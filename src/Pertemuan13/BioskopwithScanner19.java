package Pertemuan13;

import java.util.Scanner;

public class BioskopwithScanner19 {
    public static void main(String[] args) {
        int baris,kolom;
        String nama,pilihan;
        String[][] penonton = new String[4][2];
        Scanner yusril = new Scanner(System.in);

        while (true) {
        System.out.print("Masukkan nama: ");
        nama = yusril.nextLine();
        System.out.print("Masukkan baris: ");
        baris = yusril.nextInt();
        System.out.print("Masukkan kolom: ");
        kolom = yusril.nextInt();
        yusril.nextLine();
 

     penonton[baris - 1][kolom - 1] = nama;

    System.out.print("Input penonton lainnya? (y/n): ");
    pilihan = yusril.nextLine();

    if (pilihan.equalsIgnoreCase("n")) {
    break;
}
 }
    }
    
}
