package pertemuan6;

import java.util.Arrays;
import java.util.Scanner;

public class OperasiArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] data = new int[n];

        
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan nilai indeks ke-" + i + ": ");
            data[i] = input.nextInt();
        }

        
        int max = data[0], idxMax = 0;
        int min = data[0], idxMin = 0;
        int total = 0;
        int jumlahIndeksGanjil = 0;
        int jumlahIndeksGenap = 0;

        for (int i = 0; i < n; i++) {
            if (data[i] > max) {
                max = data[i];
                idxMax = i;
            }
            if (data[i] < min) {
                min = data[i];
                idxMin = i;
            }

           
            total += data[i];

            
            if (i % 2 != 0) {
                jumlahIndeksGanjil += data[i];
            } else {
                jumlahIndeksGenap += data[i];
            }
        }

        double rataRata = (double) total / n;

        System.out.println("\n--- Hasil ---");
        System.out.println("Nilai terbesar : " + max + " (indeks " + idxMax + ")");
        System.out.println("Nilai terkecil : " + min + " (indeks " + idxMin + ")");
        System.out.println("Total          : " + total);
        System.out.println("Rata-rata      : " + rataRata);
        System.out.println("Jumlah indeks ganjil : " + jumlahIndeksGanjil);
        System.out.println("Jumlah indeks genap  : " + jumlahIndeksGenap);

        
        String statusGenap = (jumlahIndeksGenap % 2 == 0) ? "Genap" : "Ganjil";
        System.out.println("Hasil jumlah indeks genap (" + jumlahIndeksGenap + ") bersifat: " + statusGenap);

        
        int[] terurut = Arrays.copyOf(data, data.length);
        Arrays.sort(terurut);
        System.out.println("Array terurut  : " + Arrays.toString(terurut));
    }
}