public class PengunjungCafe9 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja " + nomorMeja + ":");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    static int hitungTotalBelanja9(int... harga) {
        int total = 0;
        for (int i = 0; i < harga.length; i++) {
            total = total + harga[i];
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Andi", "Budi", "Citra");
        daftarPengunjung(2, "Sari");
        daftarPengunjung(3);

        System.out.println("Total belanja meja 1: Rp" + hitungTotalBelanja9(20000));
        System.out.println("Total belanja meja 2: Rp" + hitungTotalBelanja9(15000, 10000, 5000));
        System.out.println("Total belanja meja 3: Rp" + hitungTotalBelanja9(12000, 8000, 20000, 5000, 15000));
    }
}
