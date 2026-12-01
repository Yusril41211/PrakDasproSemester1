package Pertemuan13;

import java.util.Scanner;

public class Siakad19 {
    public static void main(String[] args) {
        Scanner yusril = new Scanner(System.in);
        System.out.print("Jumlah mahasiswa: ");
        int jmlMhs = yusril.nextInt();
        System.out.print("Jumlah mata kuliah: ");
        int jmlMk = yusril.nextInt();

        int[][] nilai = new int[jmlMhs][jmlMk];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPersiswa=0;

        for (int j = 0; j < nilai[i].length; j++) {
            System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
            nilai[i][j] = yusril.nextInt();
            totalPersiswa += nilai[i][j];
        }
        System.out.println("Nilai rata-rata: " + totalPersiswa / nilai[i].length);
    }
        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

        for (int i = 0; i < nilai.length; i++) {
            totalPerMatkul += nilai[i][j];
        }
        System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
    }

    }
    
}
