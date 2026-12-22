import java.util.Scanner;

public class HitungBalok9 {

    static int hitungLuas(int p, int l) {
        return p * l;
    }

    static int hitungVolume(int p, int l, int t) {
        return hitungLuas(p, l) * t;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Panjang: ");
        int p = sc.nextInt();
        System.out.print("Lebar: ");
        int l = sc.nextInt();
        System.out.print("Tinggi: ");
        int t = sc.nextInt();

        System.out.println("Luas persegi panjang      : " + hitungLuas(p, l));
        System.out.println("Volume balok              : " + hitungVolume(p, l, t));
        System.out.println("Luas permukaan balok      : " + hitungLuasPermukaanBalok(p, l, t));
    }
}
