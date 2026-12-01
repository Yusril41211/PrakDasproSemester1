package Pertemuan13;

import java.util.Scanner;

public class Siakad19 {
    public static void main(String[] args) {
        Scanner yusril = new Scanner(System.in);
        int[][] nilai = new int[4][3];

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


    }
    
}
