import java.util.Scanner;

public class HitungLingkaran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Hitung Lingkaran ===");
        System.out.print("Masukkan jari-jari: ");
        double r = input.nextDouble();

        double luas = Math.PI * r * r;
        double keliling = 2 * Math.PI * r;

        System.out.printf("%n--- Hasil Perhitungan ---%n");
        System.out.printf("Luas     : %.2f%n", luas);
        System.out.printf("Keliling : %.2f%n", keliling);

        input.close();
    }
}
