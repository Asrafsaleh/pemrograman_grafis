package SOAL;

import java.util.Scanner;

public class tugas_3_kondisi_cuaca {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukkan Persenan cuaca sekarang: ");
        double Weather = input.nextDouble ();
        
          if (Weather >= 85 && Weather<= 100) {
            System.out.println("Cuaca sekarang Sangat baik");
     
        }
        else if (Weather >= 75 && Weather < 85) {
            System.out.println("Cuaca sekarang baik");
            
        }
        else if (Weather >= 65 && Weather < 75) {
            System.out.println("Cuaca sekarang stabil");
            
        }
          else if (Weather >= 50 && Weather < 65) {
            System.out.println("Cuaca Sekarang Kurang baik");
            
        }
          else if (Weather >= 0 && Weather < 50) {
            System.out.println("Cuaca Sekarang Buruk");
            
        }
          else {
              System.out.println("Cuaca Tidak Diketahui!");
          }
              
    }
}
