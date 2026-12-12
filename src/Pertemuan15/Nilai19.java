package Pertemuan15;
import java.util.Scanner;
public class Nilai19 {
    
    static double hitungNilaiTugas () {
    return 0;
    }

    static double hitungNa(double kuis,double uts,double uas,double rataTugas){
        double na = 0.0;
        na = (0.35 * kuis) + (0.15 * uts) + (0.3 * uas) + (0.2 *rataTugas);
        return na;
    }

    static String tentukanStatus (double na){
        String status="";
        if (na>50) {
            status = "Lulus";
        }else{
            status = "Tidak lulus";
        }   
        return status;
    } 
    
    public static void main(String[] args) {
        Scanner yusril = new Scanner(System.in);
        double kuis,uts,uas;
        double tugas[] = new double[5];
        double totalTugas,rataTugas,na;
        int jumlahMhs,jumlahLulus,jumlahtidakLulus;
        char tambah;
        String nama,status;

        jumlahMhs = 0;
        jumlahLulus = 0;
        jumlahtidakLulus= 0;
        totalTugas = 0;

        do {
            totalTugas = 0;
            System.out.print("Masukan nama :");
            nama = yusril.nextLine();

            jumlahMhs++;
            
            do {
                System.out.print("masukan nilai kuis : ");
                kuis = yusril.nextDouble();
                
                if (kuis <0 || kuis>100) {
                    System.out.println("Nilai tidak valid");
                }
            } while (kuis <0 || kuis>100);
            
            do {
                System.out.print("masukan nilai uts : ");
                uts = yusril.nextDouble();
                
                if (uts <0 || uts>100) {
                    System.out.println("Nilai tidak valid");
                }
            } while (uts <0 || uts>100);
            
            do {
                System.out.print("masukan nilai uas : ");
                uas = yusril.nextDouble();
                
                if (uas <0 || uas>100) {
             System.out.println("Nilai tidak valid");
         }
       } while (uas <0 || uas>100);

       for (int i = 0; i < tugas.length; i++) {
           do {
               System.out.print("masukan nilai tugas  " + (i+1) +" : ");
               tugas [i] = yusril.nextDouble();
               
               if (tugas [i] <0 || tugas [i]>100) {
                   System.out.println("Nilai tidak valid, Ulangi input!!!");
                }
            } while (tugas [i] <0 || tugas [i] >100);
            totalTugas+= tugas [i];
        }
        rataTugas = totalTugas/tugas.length;
        System.out.println("rata tugas :" +rataTugas);
        
        na = hitungNa(kuis, uts, uas, rataTugas);
        System.out.println("Nilai akhir "+nama+":"+na);
        
        status = tentukanStatus(na);
        System.out.println("status :"+status);

        if (status.equalsIgnoreCase("Lulus")) {
            jumlahLulus ++;
            
        }else
            jumlahtidakLulus++;
        
        System.out.println("Apakah ingin menambah mahasiswa?  (y/t) :");
        tambah = yusril.next().charAt(0);
        yusril.nextLine();
        
    } while (tambah == 'y' || tambah == 'Y');
        System.out.println("Jumlah mahasiswa: "+ jumlahMhs);
        System.out.println("Jumlah mahasiswa lulus: "+jumlahLulus);
        System.out.println("Jumlah mahasiswa tidak lulus: "+jumlahtidakLulus);

    }
}
