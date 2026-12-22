import java.util.Scanner;

public class TabungKerucut9 {

    static double luasLingkaran(double r) {
        return 3.14 * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * luasLingkaran(r) + 2 * 3.14 * r * t;
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;
        do {
            System.out.println("=== MENU BANGUN RUANG ===");
            System.out.println("1. Volume Tabung");
            System.out.println("2. Luas Permukaan Tabung");
            System.out.println("3. Volume Kerucut");
            System.out.println("4. Luas Lingkaran");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilihan = sc.nextInt();

            if (pilihan == 0) {
                break;
            }

            System.out.print("Masukkan jari-jari (r): ");
            double r = sc.nextDouble();
            System.out.print("Masukkan tinggi (t): ");
            double t = sc.nextDouble();

            if (pilihan == 1) {
                System.out.println("Volume Tabung = " + volumeTabung(r, t));
            } else if (pilihan == 2) {
                System.out.println("Luas Permukaan Tabung = " + luasPermukaanTabung(r, t));
            } else if (pilihan == 3) {
                System.out.println("Volume Kerucut = " + volumeKerucut(r, t));
            } else if (pilihan == 4) {
                System.out.println("Luas Lingkaran = " + luasLingkaran(r));
            } else {
                System.out.println("Menu tidak tersedia");
            }
        } while (true);
    }
}
