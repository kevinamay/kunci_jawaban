import java.util.Scanner;

public class KasirMinimarket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char lagi;
        do {
            System.out.println("=== MINIMARKET ===");
            System.out.println("1. Roti       - Rp12.000");
            System.out.println("2. Susu       - Rp18.000");
            System.out.println("3. Telur      - Rp23.000");
            System.out.println("4. Mi Instan  - Rp3.500");
            System.out.print("Pilih menu (1-4): ");
            int menu = sc.nextInt();

            int harga = 0;
            String nama = "";
            switch (menu) {
                case 1: nama="Roti"; harga=12000; break;
                case 2: nama="Susu"; harga=18000; break;
                case 3: nama="Telur"; harga=23000; break;
                case 4: nama="Mi Instan"; harga=3500; break;
                default:
                    System.out.println("Menu tidak valid!");
                    System.out.print("Ulangi? (Y/T): ");
                    lagi = sc.next().toUpperCase().charAt(0);
                    continue;
            }

            System.out.print("Jumlah beli: ");
            int jumlah = sc.nextInt();

            int subtotal = harga * jumlah;
            double diskon = 0;
            if (subtotal > 150000) {
                diskon = 0.12 * subtotal;
            } else if (subtotal >= 75000) {
                diskon = 0.07 * subtotal;
            } else {
                diskon = 0;
            }
            double total = subtotal - diskon;

            System.out.println("\n--- STRUK ---");
            System.out.println("Barang : " + nama);
            System.out.println("Harga  : Rp" + harga);
            System.out.println("Jumlah : " + jumlah);
            System.out.println("Subtotal : Rp" + subtotal);
            System.out.println("Diskon   : Rp" + (int)diskon);
            System.out.println("TOTAL    : Rp" + (int)total);

            // for
            for (int i = 1; i <= jumlah; i++) {
                System.out.println("Terima kasih ke-" + i);
            }
            System.out.println("\n---------------\n");

            System.out.print("Transaksi lagi? (Y/T): ");
            lagi = sc.next().toUpperCase().charAt(0);
        } while (lagi == 'Y');

        System.out.println("Selesai. Terima kasih!");
    }
}

