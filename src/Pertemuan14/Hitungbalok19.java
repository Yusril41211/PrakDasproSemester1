package Pertemuan14;

import java.util.Scanner;

public class Hitungbalok19 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }
    public static void main(String[] args) {
        System.out.println("\nTanpa fungsi");
        int p1 = 4, l1 = 3, t1 = 5;
        int lp1 = 2 * (p1 * l1 + p1 * t1 + l1 * t1);
        int vol1 = p1 * l1 * t1;
        System.out.println("Balok 4x3x5: LP = " + lp1 + ", Volume = " + vol1);

        int p2 = 2, l2 = 2, t2 = 2;
        int lp2 = 2 * (p2 * l2 + p2 * t2 + l2 * t2);
        int vol2 = p2 * l2 * t2;
        System.out.println("Balok 2x2x2: LP = " + lp2 + ", Volume = " + vol2);

        int p3 = 6, l3 = 4, t3 = 3;
        int lp3 = 2 * (p3 * l3 + p3 * t3 + l3 * t3);
        int vol3 = p3 * l3 * t3;
        System.out.println("Balok 6x4x3: LP = " + lp3 + ", Volume = " + vol3);
    }
}
