import java.util.Scanner;

public class ParkirKendaraan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char lagi;
        do {
            System.out.println("=== PARKIR ===");
            System.out.println("1. Motor  (Rp2000/jam)");
            System.out.println("2. Mobil  (Rp5000/jam)");
            System.out.print("Pilih jenis (1-2): ");
            int jenis = sc.nextInt();

            int tarif = 0;
            String nama = "";
            switch (jenis) {
                case 1: nama="Motor"; tarif=2000; break;
                case 2: nama="Mobil"; tarif=5000; break;
                default:
                    System.out.println("Jenis tidak valid!");
                    System.out.print("Input lagi? (Y/T): ");
                    lagi = sc.next().toUpperCase().charAt(0);
                    continue;
            }

            int jam;
            System.out.print("Masukkan jam parkir (>0): ");
            jam = sc.nextInt();
            while (jam <= 0) {
                System.out.print("Jam harus > 0. Masukkan lagi: ");
                jam = sc.nextInt();
            }

            int total = tarif * jam;
            double bayar;
            if (jam > 12) {
                bayar = 50000; 
            } else if (jam >= 6) {
                bayar = total - (0.10 * total);
            } else {
                bayar = total;
            }

            System.out.println("\n--- STRUK PARKIR ---");
            System.out.println("Kendaraan : " + nama);
            System.out.println("Jam       : " + jam);
            System.out.println("Tarif     : Rp" + tarif + "/jam");
            System.out.println("Total Bayar: Rp" + (int)bayar);

            // for indikator durasi
            System.out.print("Indikator durasi: ");
            for (int i = 0; i < jam; i++) System.out.print("*");
            System.out.println("\n--------------------\n");

            System.out.print("Data kendaraan lain? (Y/T): ");
            lagi = sc.next().toUpperCase().charAt(0);
        } while (lagi == 'Y');

        System.out.println("Terima kasih telah menggunakan parkir kami.");
    }
}

