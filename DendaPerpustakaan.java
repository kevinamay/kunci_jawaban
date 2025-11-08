import java.util.Scanner;

public class DendaPerpustakaan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char lagi;
        do {
            System.out.println("=== PERPUSTAKAAN ===");
            System.out.println("1. Reguler (Rp1000/hari)");
            System.out.println("2. Premium (Rp500/hari)");
            System.out.print("Pilih tipe (1-2): ");
            int tipe = sc.nextInt();

            int dendaDasar;
            String namaTipe;
            switch (tipe) {
                case 1: namaTipe="Reguler"; dendaDasar=1000; break;
                case 2: namaTipe="Premium"; dendaDasar=500;  break;
                default:
                    System.out.println("Tipe tidak valid!");
                    System.out.print("Ulangi? (Y/T): ");
                    lagi = sc.next().toUpperCase().charAt(0);
                    continue;
            }

            System.out.print("Jumlah buku (N>1): ");
            int n = sc.nextInt();
            while (n <= 1) {
                System.out.print("N harus (> 1) Masukkan lagi: ");
                n = sc.nextInt();
            }

            int totalBayar = 0;
            for (int i = 1; i <= n; i++) {
                System.out.print("Hari terlambat buku ke-" + i + ": ");
                int hari = sc.nextInt();
                int biaya = hari * dendaDasar;

                if (hari > 14) {
                    biaya += 5000;
                } else if (hari >= 7) {
                    biaya += 2000;
                } // else tidak ada penalti tetap

                totalBayar += biaya;
            }

            System.out.println("\n--- RINCIAN ---");
            System.out.println("Tipe    : " + namaTipe);
            System.out.println("Total denda: Rp" + totalBayar);
            System.out.println("------------\n");

            System.out.print("Hitung lagi? (Y/T): ");
            lagi = sc.next().toUpperCase().charAt(0);
        } while (lagi == 'Y');

        System.out.println("Selesai. Kembalikan buku tepat waktu ya!");
    }
}
