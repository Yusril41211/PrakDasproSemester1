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
        System.out.println("Dengan fungsi");
        System.out.println("Balok 4x3x5: LP = " + hitungLuasPermukaanBalok(4, 3, 5)
                + ", Volume = " + hitungVolume(5, 4, 3));
        System.out.println("Balok 2x2x2: LP = " + hitungLuasPermukaanBalok(2, 2, 2)
                + ", Volume = " + hitungVolume(2, 2, 2));
        System.out.println("Balok 6x4x3: LP = " + hitungLuasPermukaanBalok(6, 4, 3)
                + ", Volume = " + hitungVolume(3, 6, 4));
}
}
