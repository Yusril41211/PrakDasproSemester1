package Pertemuan15;

import java.util.Scanner;

public class pegawai19 {

    static int cariJamTerbanyak(int[] jam) {
        int maks = jam[0];
        for (int i = 1; i < 5; i++) {
            if (jam[i] > maks) {
                maks = jam[i];
            }
        }
        return maks;
    }
    static String tentukanStatusLembur(int total) {
        if (total > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
    public static void main(String[] args) {
        Scanner yusril = new Scanner(System.in);

        int n, i, j, totalPeg, terbanyak, hariMaks;
        String status;

        System.out.print("Jumlah pegawai: ");
        n = yusril.nextInt();
        yusril.nextLine(); 

        String[] nama = new String[n];
        int[][] jam = new int[n][5];
        int[] jamPegawai = new int[5];
        int[] totalHari = new int[5];

        for (j = 0; j < 5; j++) {
            totalHari[j] = 0;
        }

        for (i = 0; i < n; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = yusril.nextLine();
            for (j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jam[i][j] = yusril.nextInt();
                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jam[i][j] = yusril.nextInt();
                }
            }
            yusril.nextLine();
        }

        System.out.println();
        for (i = 0; i < n; i++) {
            totalPeg = 0;
            for (j = 0; j < 5; j++) {
                jamPegawai[j] = jam[i][j];
                totalPeg = totalPeg + jam[i][j];
                totalHari[j] = totalHari[j] + jam[i][j];
            }
            terbanyak = cariJamTerbanyak(jamPegawai);
            status = tentukanStatusLembur(totalPeg);
            System.out.println(nama[i] + " | Jam terbanyak: " + terbanyak
               + " | Total: " + totalPeg + " | Status: " + status);
        }

        System.out.println();
        hariMaks = 0;
        for (j = 0; j < 5; j++) {
            System.out.println("Total hari " + (j + 1) + ": " + totalHari[j]);
            if (totalHari[j] > totalHari[hariMaks]) {
                hariMaks = j;
            }
        }
        System.out.println("Hari dengan total tertinggi: hari " + (hariMaks + 1));

        yusril.close();
    }
}
