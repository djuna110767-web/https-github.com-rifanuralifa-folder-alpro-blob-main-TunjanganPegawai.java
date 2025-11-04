import java.util.Scanner;

public class HitungTunjangan {
    static double hitungTunjangan(double gajiKotor, int jumlahAnak) {
        if (jumlahAnak < 3) {
            return 0.2 * gajiKotor;
        } else {
            return 0.3 * gajiKotor;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double gajiKotor, tunjangan;
        int jumlahAnak;

        System.out.print("Masukkan gaji kotor : ");
        gajiKotor = input.nextDouble();

        System.out.print("Masukkan jumlah anak : ");
        jumlahAnak = input.nextInt();

        tunjangan = hitungTunjangan(gajiKotor, jumlahAnak);
        System.out.println("Besar tunjangan yang diterima : " + tunjangan);
    }
}