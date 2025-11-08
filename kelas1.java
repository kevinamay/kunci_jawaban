import java.util.Scanner;

public class kelas1 {
    public static void main(String[] args) {
        int lebar, panjang, sisi, alas, tinggi, luasPersegiPanjang, luasPersegi, luasSegitiga, huruf;
        // --- VARIABEL BARU ---
        String nama; 
        int npm;     
        char ulang;  
        Scanner scan = new Scanner(System.in);
        // --- BAGIAN 1: INPUT NAMA & NPM (Dilakukan sekali di awal) ---
        System.out.println("Masukan Nama Anda = ");
        nama = scan.nextLine(); 
        System.out.println("Masukan 2 Digit Terakhir NPM = ");
        npm = scan.nextInt();                                                                                                                                                                                 
        // --- BAGIAN 2: VALIDASI NPM (WHILE) ---
        while (npm <= 0) {
            System.out.println("NPM harus angka positif! Masukan lagi:");
            npm = scan.nextInt();
        }
        // --- BAGIAN 3: MENU BERULANG (DO-WHILE) ---
        do {
            // Tampilkan menu pilihan
            System.out.println("\n===== MENU UTAMA =====");
            System.out.println("Halo, " + nama + " (NPM: " + npm + ")");
            System.out.println("1. Hitung Luas Persegi Panjang");
            System.out.println("2. Hitung Luas Persegi");
            System.out.println("3. Hitung Luas Segitiga");
            System.out.println("4. Cetak Nama (Tugas FOR)"); // Menu baru
            System.out.print("Pilih 1-4 = "); // Diupdate jadi 1-4
            huruf = scan.nextInt();
            switch (huruf) {
                case 1:
                    System.out.print("Masukan panjang =");
                    panjang = scan.nextInt();
                    System.out.print("Masukan lebar =");
                    lebar = scan.nextInt();
                    luasPersegiPanjang = panjang * lebar;
                    System.out.println("Luas Persegi Panjang =" + luasPersegiPanjang);
                    if (luasPersegiPanjang >= 30) { System.out.println("Besar"); } 
                    else if (luasPersegiPanjang >= 20) { System.out.println("Sedang"); } 
                    else { System.out.println("Kecil"); }
                    break;
                case 2:
                    System.out.print("Masukan sisi =");
                    sisi = scan.nextInt();
                    luasPersegi = sisi * sisi;
                    System.out.println("Luas Persegi =" + luasPersegi);
                    if (luasPersegi >= 30) { System.out.println("Besar"); } 
                    else if (luasPersegi >= 20) { System.out.println("Sedang"); } 
                    else { System.out.println("Kecil"); }
                    break;
                case 3:
                    System.out.print("Masukan panjang alas =");
                    alas = scan.nextInt();
                    System.out.print("Masukan tinggi =");
                    tinggi = scan.nextInt();
                    luasSegitiga = (alas * tinggi) / 2;
                    System.out.println("Luas Segitiga =" + luasSegitiga);
                    if (luasSegitiga >= 30) { System.out.println("Besar"); } 
                    else if (luasSegitiga >= 20) { System.out.println("Sedang"); } 
                    else { System.out.println("Kecil"); }
                    break;
                // --- BAGIAN 4: MENU BARU (FOR LOOP) ---
                case 4:
                    System.out.println("Mencetak nama " + nama + " sebanyak " + npm + " kali:");
                    // Ini adalah loop 'for' yang menggunakan NPM
                    for (int i = 1; i <= npm; i++) {
                        System.out.println(i + ". Halo, " + nama);
                    }
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia (Pilih 1-4)");
            }
            // Konfirmasi untuk loop do-while
            System.out.print("\nApakah Anda ingin kembali ke menu? (y/t): ");
            ulang = scan.next().charAt(0);
            System.out.println("-------------------------------------");
        } while (ulang == 'y' || ulang == 'Y'); // Kondisi perulangan
        System.out.println("Program selesai. Terima kasih, " + nama + "!");
        scan.close(); // Menutup scanner
    }
}
