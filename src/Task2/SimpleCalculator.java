package Task2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in); // <-- Tambahkan ini

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        double penjumlahan = angka1 + angka2;
        double pengurangan = angka1 - angka2;
        double perkalian = angka1 * angka2;
        Double pembagian = null;
        Double modulus = null;

        if (angka2 != 0) {
            pembagian = angka1 / angka2;
            modulus = angka1 % angka2;
        }

        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.printf("Penjumlahan   : %.2f + %.2f = %.2f%n", angka1, angka2, penjumlahan);
        System.out.printf("Pengurangan   : %.2f - %.2f = %.2f%n", angka1, angka2, pengurangan);
        System.out.printf("Perkalian     : %.2f * %.2f = %.2f%n", angka1, angka2, perkalian);

        if (pembagian != null) {
            System.out.printf("Pembagian     : %.2f / %.2f = %.2f%n", angka1, angka2, pembagian);
            System.out.printf("Modulus       : %.2f %% %.2f = %.2f%n", angka1, angka2, modulus);
        } else {
            System.out.println("Pembagian     : Error (pembagian dengan nol!)");
            System.out.println("Modulus       : Error (modulus dengan nol!)");
        }

        scanner.close();
    }
}
