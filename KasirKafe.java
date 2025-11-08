import java.util.Scanner;

public class KasirKafe {

    public static void main(String[] args) {
        // Inisialisasi Scanner untuk input pengguna
        Scanner input = new Scanner(System.in);

        String namaPemesan;
        int pilihanMenu;
        int kuantitas;
        double totalTagihan = 0;
        double hargaSatuan = 0;
        double subtotal;
        double diskon;
        boolean lanjutPesan = true;

        // 1. Input Nama (Menggunakan Scanner)
        System.out.print("Masukkan nama Anda: ");
        namaPemesan = input.nextLine();
        System.out.println("======================================");
        System.out.println("Selamat Datang di Kafe Sederhana, " + namaPemesan + "!");

        // 2. Perulangan Menu (Menggunakan do-while)
        do {
            System.out.println("\n--- MENU KAFE ---");
            System.out.println("1. Kopi       (Rp 20.000)");
            System.out.println("2. Teh        (Rp 15.000)");
            System.out.println("3. Jus        (Rp 25.000)");
            System.out.println("4. Selesai / Bayar");
            System.out.print("Silakan pilih menu (1-4): ");
            
            pilihanMenu = input.nextInt();
            
            hargaSatuan = 0; // Reset harga satuan setiap iterasi

            // 3. Pilihan Menu (Menggunakan switch case)
            switch (pilihanMenu) {
                case 1:
                    System.out.println("Anda memilih Kopi.");
                    hargaSatuan = 20000;
                    break;
                case 2:
                    System.out.println("Anda memilih Teh.");
                    hargaSatuan = 15000;
                    break;
                case 3:
                    System.out.println("Anda memilih Jus.");
                    hargaSatuan = 25000;
                    break;
                case 4:
                    System.out.println("Menghitung total tagihan...");
                    lanjutPesan = false; // Menghentikan perulangan do-while
                    break; // Keluar dari switch
                default:
                    System.out.println("Pilihan tidak valid. Silakan pilih 1-4.");
                    continue; // Melanjutkan ke iterasi do-while berikutnya
            }

            // Hanya proses jika pengguna memilih minuman (bukan pilihan 4 atau default)
            if (pilihanMenu >= 1 && pilihanMenu <= 3) {
                
                // 4. Input Kuantitas (Menggunakan while untuk validasi)
                System.out.print("Masukkan jumlah pesanan: ");
                kuantitas = input.nextInt();
                
                while (kuantitas <= 0) {
                    System.out.println("Jumlah pesanan harus lebih dari 0.");
                    System.out.print("Masukkan jumlah pesanan yang valid: ");
                    kuantitas = input.nextInt();
                }

                // 5. Simulasi Persiapan (Menggunakan for)
                for (int i = 1; i <= kuantitas; i++) {
                    System.out.println("Menyiapkan pesanan ke-" + i + "...");
                    // (Simulasi jeda, opsional)
                    // try { Thread.sleep(500); } catch (InterruptedException e) {}
                }

                // Perhitungan subtotal awal
                subtotal = hargaSatuan * kuantitas;

                // 6. Perhitungan Diskon (Menggunakan if-else if-else)
                if (kuantitas > 10) {
                    diskon = subtotal * 0.10; // Diskon 10%
                    System.out.printf("Anda mendapat diskon 10%% (Rp %.0f)\n", diskon);
                } else if (kuantitas > 5) {
                    diskon = subtotal * 0.05; // Diskon 5%
                    System.out.printf("Anda mendapat diskon 5%% (Rp %.0f)\n", diskon);
                } else {
                    diskon = 0; // Tidak ada diskon
                    System.out.println("Tidak ada diskon untuk pesanan ini.");
                }

                // Hitung subtotal akhir setelah diskon
                subtotal = subtotal - diskon;
                
                // 7. Akumulasi Total Tagihan
                totalTagihan = totalTagihan + subtotal;
                
                System.out.printf("Subtotal untuk pesanan ini: Rp %.0f\n", subtotal);
                System.out.printf("Total Tagihan Sementara: Rp %.0f\n", totalTagihan);
            }

        } while (lanjutPesan); // Kondisi do-while

        // 8. Selesai (Mencetak total tagihan akhir)
        System.out.println("======================================");
        System.out.println("Terima kasih, " + namaPemesan + "!");
        System.out.printf("Total tagihan akhir Anda adalah: Rp %.0f\n", totalTagihan);
        System.out.println("======================================");

        input.close(); // Menutup scanner
    }
}