package Pertemuan14;

import java.util.Scanner;

public class kafe19 {
    public static void menu(String namaPelanggan,boolean isMember) {
        System.out.println("Selamat Datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian! ");
        }
        System.out.println("===== MENU RESTO KAFE   =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("=========================");
    System.out.println("Silahkan pilih menu yang Anda Inginkan.");


    }
public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    menu("Andi", true);

    int totalBayar = 0;
    while (true) {
        System.out.print("\nNomor menu (0 untuk selesai): ");
        int pilihanMenu = sc.nextInt();
        if (pilihanMenu == 0) break;
        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia");
            continue;
        }
        System.out.print("Jumlah item: ");
        int banyakItem = sc.nextInt();
        totalBayar += hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);
    }
    System.out.println("Total keseluruhan: Rp" + totalBayar);
}
}
