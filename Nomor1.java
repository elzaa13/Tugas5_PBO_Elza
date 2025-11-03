
package PBO_5;

import java.util.Scanner;

public class Nomor1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int terbesar, terkecil, bilangan;

        System.out.print("Masukkan bilangan ke-1: ");
        bilangan = input.nextInt();
        terbesar = terkecil = bilangan;

        for (int i = 2; i <= 10; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            bilangan = input.nextInt();

            if (bilangan > terbesar) terbesar = bilangan;
            if (bilangan < terkecil) terkecil = bilangan;
        }

        System.out.println("Bilangan terbesar: " + terbesar);
        System.out.println("Bilangan terkecil: " + terkecil);
    }
}

