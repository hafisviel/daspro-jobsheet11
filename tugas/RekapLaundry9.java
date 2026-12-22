import java.util.Scanner;

public class RekapLaundry9 {

    static void inputData(int[][] data) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan ke-" + (i + 1) + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data) {
        System.out.println("=== REKAP BERAT CUCIAN ===");
        for (int i = 0; i < data.length; i++) {
            System.out.print("Layanan ke-" + (i + 1) + " : ");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + " kg  ");
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total = total + data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] namaLayanan) {
        int idxTertinggi = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxTertinggi)) {
                idxTertinggi = i;
            }
        }
        System.out.println("Layanan dengan berat terbanyak: " + namaLayanan[idxTertinggi] + " (" + totalPerLayanan(data, idxTertinggi) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxTersibuk = 0;
        for (int j = 1; j < jumlahHari; j++) {
            int totalHariIni = 0;
            int totalHariBanding = 0;
            for (int i = 0; i < data.length; i++) {
                totalHariIni = totalHariIni + data[i][j];
                totalHariBanding = totalHariBanding + data[i][idxTersibuk];
            }
            if (totalHariIni > totalHariBanding) {
                idxTersibuk = j;
            }
        }
        return idxTersibuk;
    }

    static void tampilPendapatan(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        int totalPendapatan = 0;
        System.out.println("=== PENDAPATAN PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * hargaPerKg[i];
            System.out.println(namaLayanan[i] + " : Rp" + pendapatan);
            totalPendapatan = totalPendapatan + pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Jumlah hari: ");
        int jumlahHari = sc.nextInt();

        int[][] data = new int[jumlahLayanan][jumlahHari];
        String[] namaLayanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            namaLayanan[i] = sc.next();
            System.out.print("Harga per kg layanan ke-" + (i + 1) + ": ");
            hargaPerKg[i] = sc.nextInt();
        }

        inputData(data);
        tampilTabel(data);

        System.out.println("=== TOTAL PER LAYANAN ===");
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println(namaLayanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi(data, namaLayanan);
        System.out.println("Hari tersibuk: Hari ke-" + (hariTersibuk(data) + 1));
        tampilPendapatan(data, namaLayanan, hargaPerKg);
    }
}
