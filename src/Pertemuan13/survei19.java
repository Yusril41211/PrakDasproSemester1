package Pertemuan13;
import java.util.Scanner;

public class survei19 {
    public static void main(String[] args) {
        Scanner yusril = new Scanner(System.in);
        int[][] survei = new int[10][6];

        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));

            for (int j = 0; j < survei[i].length; j++) {
                int jawaban;

                do {
                    System.out.print("Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                    jawaban = yusril.nextInt();

                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("Jawaban harus antara 1 sampai 5!");
                    }
                } while (jawaban < 1 || jawaban > 5);

                survei[i][j] = jawaban;
            }
        }
        double totalSemua = 0;

        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap responden:");

        for (int i = 0; i < survei.length; i++) {
            double totalPerResponden = 0;

            for (int j = 0; j < survei[i].length; j++) {
                totalPerResponden += survei[i][j];
            }

            totalSemua += totalPerResponden;
            System.out.printf("Responden %d: %.2f%n", (i + 1), totalPerResponden / survei[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap pertanyaan:");

        for (int j = 0; j < survei[0].length; j++) {
            double totalPerPertanyaan = 0;

            for (int i = 0; i < survei.length; i++) {
                totalPerPertanyaan += survei[i][j];
            }

            System.out.printf("Pertanyaan %d: %.2f%n", (j + 1), totalPerPertanyaan / survei.length);
        }

        int jumlahData = survei.length * survei[0].length;
        System.out.println("\n========================================");
        System.out.printf("Rata-rata keseluruhan: %.2f%n", totalSemua / jumlahData);

        yusril.close();
    }
}
