import java.util.Scanner;

public class Kafe9 {

    static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda member, dapatkan diskon 10%");
        } else {
            System.out.println("Daftar member untuk mendapatkan diskon 10%");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
        System.out.println("=== MENU KAFE ===");
        System.out.println("1. Kopi Susu  - Rp15000");
        System.out.println("2. Es Teh     - Rp10000");
        System.out.println("3. Air Putih  - Rp8000");
        System.out.println("4. Coklat Panas - Rp12000");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Member? (y/n): ");
        String status = sc.next();
        System.out.print("Jam kunjung (0-23): ");
        int jam = sc.nextInt();

        boolean isMember = false;
        if (status.equals("y")) {
            isMember = true;
        }

        Menu(nama, isMember, jam);
    }
}
