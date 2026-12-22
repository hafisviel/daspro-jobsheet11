import java.util.Scanner;

public class Kafe9 {

    static int[] hargaMenu = {15000, 10000, 8000, 12000, 20000, 18000};

    static void Menu() {
        System.out.println("=== MENU KAFE ===");
        System.out.println("1. Kopi Susu    - Rp15000");
        System.out.println("2. Es Teh       - Rp10000");
        System.out.println("3. Air Putih    - Rp8000");
        System.out.println("4. Coklat Panas - Rp12000");
        System.out.println("5. Roti Bakar   - Rp20000");
        System.out.println("6. Mie Goreng   - Rp18000");
    }

    static int hitungTotalHarga9(int pilihanMenu, int banyakItem) {
        return hargaMenu[pilihanMenu - 1] * banyakItem;
    }

    static int hitungDiskon9(int total, String kodePromo, boolean isMember) {
        int diskon = 0;
        if (kodePromo.equals("DISKON50")) {
            diskon = total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon = total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            diskon = diskon + total * 10 / 100;
        }
        return diskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu();

        int totalBayar = 0;
        String jawab = "y";
        do {
            System.out.print("Pilih menu (1-6): ");
            int pilihanMenu = sc.nextInt();
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }
            System.out.print("Banyak item: ");
            int banyakItem = sc.nextInt();
            totalBayar = totalBayar + hitungTotalHarga9(pilihanMenu, banyakItem);
            System.out.println("Total sementara: Rp" + totalBayar);
            System.out.print("Tambah pesanan? (y/t): ");
            jawab = sc.next();
        } while (jawab.equals("y"));

        System.out.print("Masukkan kode promo (jika ada): ");
        String kodePromo = sc.next();
        System.out.print("Member? (y/n): ");
        String status = sc.next();

        boolean isMember = false;
        if (status.equals("y")) {
            isMember = true;
        }

        int diskon = hitungDiskon9(totalBayar, kodePromo, isMember);
        System.out.println("Total harga : Rp" + totalBayar);
        System.out.println("Diskon      : Rp" + diskon);
        System.out.println("Total bayar : Rp" + (totalBayar - diskon));
    }
}
