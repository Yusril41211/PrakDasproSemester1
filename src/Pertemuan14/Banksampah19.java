package Pertemuan14;

import java.util.Scanner;

public class Banksampah19 {
    static double[] inputSetoran(int n, Scanner sc) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== Data Setoran ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d : %.2f kg%n", i + 1, setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double s : setoran) {
            total += s;
        }
        return total;
    }
    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }
    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double HARGA_PER_KG = 3000;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n, sc);

        tampilSetoran(setoran);

        System.out.println("\n=== Saldo Setiap Nasabah (Rp" + (int) HARGA_PER_KG + "/kg) ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], HARGA_PER_KG);
            System.out.printf("Nasabah ke-%d : Rp%,.0f%n", i + 1, saldo);
        }

        System.out.printf("%nTotal setoran seluruh nasabah : %.2f kg%n", totalSetoran(setoran));

        int idx = nasabahTerbanyak(setoran);
        System.out.printf("Nasabah dengan setoran terbanyak : nasabah ke-%d (%.2f kg)%n",
                idx + 1, setoran[idx]);

        sc.close();
    }
}

