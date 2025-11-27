package SOAL;
import java.util.Scanner;

public class tugas_4_kelembapan_udara {
         public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukkan Tingkat Kelembapan udara sekarang : ");
        double KelembapanUdara = input.nextDouble ();
        
          if ( KelembapanUdara >= 65 &&  KelembapanUdara<= 100) {
            System.out.println("Kelembapan udara tinggi!, Potensi Terjadi Panas, dan hujan");
        }
          else if ( KelembapanUdara >= 50 &&  KelembapanUdara < 65) {
            System.out.println("Kelembapan udara sedang!, Potensi terjadi Pancaroba!");
            
        }
          else if ( KelembapanUdara >= 0 &&  KelembapanUdara < 50) {
            System.out.println("Kelembapan udara rendah!, Potensi adanya Salju, dan Musim gugur ");
            
        }
          else {
              System.out.println("Kelembapan Tidak Diketahui!");
          }
              
    }
}
    
    

