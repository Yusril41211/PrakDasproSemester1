package Pertemuan15;
import java.util.Scanner;

public class internet19 {
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int berhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
           total+= nilai; 
        }

        if (berhasil == 0) {
            return 0;
        }
        return  total/berhasil;
    }
    static String tentukanStatus(double rata) {
        if (rata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Scanner yusril = new Scanner(System.in);

        double[] hasil = new double[5];
        double rata;
        int i, gagal;
        String status;

        gagal = 0;
        for (i = 0; i < 5; i++) {
            System.out.print("Masukkan hasil uji ke-" + (i + 1) + " (Mbps): ");
            hasil[i] = yusril.nextDouble();
            if (hasil[i] == 0) {
                gagal++;
            }
        }

        rata = hitungRataRata(hasil, gagal);
        status = tentukanStatus(rata);

        System.out.println("Uji gagal : " + gagal);
        System.out.println("Rata-rata : " + rata);
        System.out.println("Status    : " + status);

        yusril.close();
    }
}
