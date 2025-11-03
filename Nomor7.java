
package PBO_5;

public class Nomor7 {
    public static void main(String[] args) {
        int i = 0;
        System.out.println("Perbedaan i++ dan ++i menggunakan while:");

        System.out.println("\nMenggunakan i++:");
        i = 0;
        while (i < 5) {
            System.out.println(i++);
        }

        System.out.println("\nMenggunakan ++i:");
        i = 0;
        while (i < 5) {
            System.out.println(++i);
        }
    }
}

