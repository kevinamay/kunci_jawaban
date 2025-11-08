import java.util.Scanner;

// Nama kelas bisa diganti, misal prLesModifikasi
public class dicoba2 {
    public static void main(String[] args) {
        // Variabel Anda tetap sama
        int l, p, s, a, t, lpp, lp, ls, huruf;

        // Variabel tambahan untuk loop do-while
        char ulang; 
        Scanner scan = new Scanner(System.in);

        // 1. Implementasi loop DO-WHILE untuk mengulang program utama
        do {
            System.out.println("Pilih jenis bangun datar:");
            System.err.println("1. Persegi Panjang");
            System.err.println("2. Persegi");
            System.err.println("3. Segitiga");
            System.out.print("Pilih 1-3 ="); 
            huruf = scan.nextInt();
            
            switch (huruf) {
                case 1:
                System.out.print("menghitung luas persegi panjang");
                    System.out.print("Masukan panjang =");
                    p = scan.nextInt();
                    // 2. Implementasi loop WHILE untuk validasi input
                    while (p <= 0) {
                        System.out.println("Panjang harus positif! Masukan lagi:");
                        p = scan.nextInt();
                    }

                    System.out.print("Masukan lebar =");
                    l = scan.nextInt();
                    // 2. Implementasi loop WHILE untuk validasi input
                    while (l <= 0) {
                        System.out.println("Lebar harus positif! Masukan lagi:");
                        l = scan.nextInt();
                    }

                    lpp = p * l;
                    System.out.println("Luas Persegi Panjang =" + lpp);
                    if (lpp >= 30) { System.out.println("Besar"); } 
                    else if (lpp >= 20) { System.out.println("Sedang"); } 
                    else { System.out.println("Kecil"); }
                    break;
                
                case 2:
                    System.out.print("menghitung luas persegi");
                    System.out.print("Masukan sisi =");
                    s = scan.nextInt();
                    // 2. Implementasi loop WHILE untuk validasi input
                    while (s <= 0) {
                        System.out.println("Sisi harus positif! Masukan lagi:");
                        s = scan.nextInt();
                    }

                    lp = s * s;
                    System.out.println("Luas Persegi =" + lp);
                    if (lp >= 30) { System.out.println("Besar"); } 
                    else if (lp >= 20) { System.out.println("Sedang"); } 
                    else { System.out.println("Kecil"); }
                    break;
                
                case 3:
                    System.out.print("Masukan panjang alas =");
                    a = scan.nextInt();
                    // (Tambahkan validasi 'while (a <= 0)' di sini jika mau)

                    System.out.print("Masukan tinggi =");
                    t = scan.nextInt();
                    // (Tambahkan validasi 'while (t <= 0)' di sini jika mau)

                    ls = (a * t) / 2;
                    System.out.println("Luas Segitiga =" + ls);
                    if (ls >= 30) { System.out.println("Besar"); } 
                    else if (ls >= 20) { System.out.println("Sedang"); } 
                    else { System.out.println("Kecil"); }

                    // 3. Implementasi loop FOR (Versi Mudah)
                    System.out.println("Hitung mundur dari tinggi (" + t + "):");
                    
                    // Loop menghitung mundur dari t sampai 1
                    for (int i = t; i >= 1; i--) {
                        System.out.println(i);
                    }
                    break;
                
                default:
                    System.out.println("Pilihan tidak tersedia");
            }

            // 1. Bagian konfirmasi dari loop DO-WHILE
            System.out.print("\nApakah Anda ingin menghitung lagi? (y/t): ");
            ulang = scan.next().charAt(0);
            System.out.println("-------------------------------------");

        } while (ulang == 'y' || ulang == 'Y'); // Kondisi perulangan

        System.out.println("Program selesai. Terima kasih!");
        scan.close(); // Menutup scanner
    }
}