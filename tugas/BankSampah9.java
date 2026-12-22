import java.util.Scanner;

public class BankSampah9 {

    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total = total + setoran[i];
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxTerbesar = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbesar]) {
                idxTerbesar = i;
            }
        }
        return idxTerbesar;
    }

    public static void main(String[] args) {
        double hargaPerKg = 3000;

        System.out.print("Jumlah nasabah: ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);
        System.out.println("=== DATA SETORAN ===");
        tampilSetoran(setoran);

        System.out.println("Total setoran: " + totalSetoran(setoran) + " kg");

        System.out.println("=== SALDO NASABAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : Rp" + hitungSaldo(setoran[i], hargaPerKg));
        }

        int idxTerbanyak = nasabahTerbanyak(setoran);
        System.out.println("Nasabah dengan setoran terbanyak: nasabah ke-" + (idxTerbanyak + 1) + " (" + setoran[idxTerbanyak] + " kg)");
    }
}
