package pertemuan6;

import java.util.InputMismatchException;
import java.util.Scanner;

public class RataRataException {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah bilangan: ");
            int n = input.nextInt();

            double[] angka = new double[n];
            double total = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
                angka[i] = input.nextDouble();
                total += angka[i];
            }

            double rataRata = (n > 0) ? (total / n) : 0;
            System.out.println("Rata-rata = " + rataRata);
        } catch (InputMismatchException e) {
            System.out.println("Error: Input harus berupa bilangan!");
        } catch (NegativeArraySizeException e) {
            System.out.println("Error: Jumlah bilangan tidak boleh negatif!");
        }
    }
}
