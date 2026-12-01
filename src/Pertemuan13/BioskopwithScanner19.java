package Pertemuan13;

import java.util.Scanner;

public class BioskopwithScanner19 {
    public static void main(String[] args) {
        int baris,kolom,menu;
        String nama,pilihan;
        String[][] penonton = new String[4][2];
        Scanner yusril = new Scanner(System.in);

        do {
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = yusril.nextInt();
            yusril.nextLine();
        
        switch (menu) {
        case 1:
            while (true) {
        System.out.print("Masukkan nama: ");
        nama = yusril.nextLine();

        while(true) {
        System.out.print("Masukkan baris: ");
        baris = yusril.nextInt();
        System.out.print("Masukkan kolom: ");
        kolom = yusril.nextInt();
        yusril.nextLine();

        if (baris < 1 || baris > penonton.length  || kolom < 1 || kolom > penonton[0].length) {
       System.out.println("Baris/kolom tidak tersedia! (baris 1-"
       + penonton.length + ", kolom 1-"
       + penonton[0].length + ")");
      } else {
        break;
     }
     }
 
     penonton[baris - 1][kolom - 1] = nama;

    System.out.print("Input penonton lainnya? (y/n): ");
    pilihan = yusril.nextLine();

    if (pilihan.equalsIgnoreCase("n")) {
    break;
}
 }
 break;

   case 2:
    System.out.println("\nDaftar penonton:");
    for (int i = 0; i < penonton.length; i++) {
    for (int j = 0; j < penonton[i].length; j++) {
    System.out.print(penonton[i][j] + "\t");
    }
    System.out.println();
    }
    break;

    case 3:
    System.out.println("Terima kasih.");
    break;

    default:
    System.out.println("Menu tidak valid!");
    }
        } while (menu != 3);
    }
}

