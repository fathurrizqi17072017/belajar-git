import java.util.Scanner;

/**
 * Menghitung luas dan keliling segitiga siku-siku.
 * Rumus:
 *   Luas     = 1/2 * alas * tinggi
 *   Keliling = alas + tinggi + sisi miring
 *   Sisi miring dicari dengan Pythagoras: sqrt(alas^2 + tinggi^2)
 */
public class HitungSegitiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Hitung Segitiga Siku-Siku ===");
        System.out.print("Masukkan alas   : ");
        double alas = input.nextDouble();
        System.out.print("Masukkan tinggi : ");
        double tinggi = input.nextDouble();

        double luas = 0.5 * alas * tinggi;
        double sisiMiring = Math.sqrt(alas * alas + tinggi * tinggi);
        double keliling = alas + tinggi + sisiMiring;

        System.out.printf("%n--- Hasil Perhitungan ---%n");
        System.out.printf("Sisi miring : %.2f%n", sisiMiring);
        System.out.printf("Luas        : %.2f%n", luas);
        System.out.printf("Keliling    : %.2f%n", keliling);

        input.close();
    }
}
