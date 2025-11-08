import java.util.Scanner;
public class prLes {
    public static void main(String[] args) {
        int l,p,s,a,t,lpp,lp,ls,huruf;
        Scanner scan = new Scanner(System.in);
        System.out.print("Pilih 1-3 =");
        huruf = scan.nextInt();
        switch (huruf){
            case 1:
                System.out.print("Masukan panjang =");
                p = scan.nextInt();
                System.out.print("Masukan lebar =");
                l = scan.nextInt();
                lpp = p * l;
                System.out.println("Luas Persegi Panjang =" + lpp);
                if (lpp >= 30){System.out.println("Besar");}
                else if (lpp >= 20){System.out.println("Sedang");}
                else {System.out.println("Kecil");}
                break;
            case 2:
                System.out.print("Masukan sisi =");
                s = scan.nextInt();
                lp = s * s;
                System.out.println("Luas Persegi =" + lp);
                if (lp >= 30){System.out.println("Besar");}
                else if (lp >= 20){System.out.println("Sedang");}
                else {System.out.println("Kecil");}
                break;
            case 3:
                System.out.print("Masukan panjang alas =");
                a = scan.nextInt();
                System.out.print("Masukan tinggi =");
                t = scan.nextInt();
                ls = (a * t) / 2;
                System.out.println("Luas Segitiga =" + ls);
                if (ls >= 30){System.out.println("Besar");}
                else if (ls >= 20){System.out.println("Sedang");}
                else {System.out.println("Kecil");}
                break;
            default:
                System.out.println("Pilihan tidak tersedia");
        }
    }
}
