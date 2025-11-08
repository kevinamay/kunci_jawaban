import java.util.Scanner;
public class dicoba {
    public static void main(String[] args) {
        
        int nilaikimia,nilaibiologi,nilaifisika,totalnilaiwajib,totalnilaipeminat,nilaibahasa,nilaimatematika,nilaipenjas,jumlah;
Scanner scan = new Scanner(System.in);
           System.out.println("pilih 1-2");
           jumlah = scan.nextInt();
           switch (jumlah){
               case 1:
                   System.out.println("hitung total nilai wajib"+jumlah);
                              System.out.print("masukan nilai kimima =");
                              nilaikimia = scan.nextInt();
                              System.out.print("masukan nilai biologi =");
                              nilaibiologi = scan.nextInt();
                              System.out.print("masukan nilai fisika =");
                              nilaifisika = scan.nextInt();
                              totalnilaiwajib= (nilaifisika + nilaikimia + nilaibiologi)/3;
                              System.out.println(totalnilaiwajib);
                              if (totalnilaiwajib >=80){System.out.println("a");}
                               else if (totalnilaiwajib >=65){System.out.println("b");}
                               else if (totalnilaiwajib >=45){System.out.println("c");}
                               else {System.out.println("anda tidak lulus");}
               break;
                  case 2:
                   System.out.println("hitung total nilai wajib"+jumlah);
                              System.out.print("masukan nilai bahasa =");
                              nilaibahasa = scan.nextInt();
                              System.out.print("masukan nilai mateamatika =");
                              nilaimatematika = scan.nextInt();
                              System.out.print("masukan nilai penjas =");
                              nilaipenjas = scan.nextInt();
                              totalnilaipeminat= (nilaibahasa + nilaimatematika + nilaipenjas)/3;
                              System.out.println(totalnilaipeminat);
                              if (totalnilaipeminat >=80){System.out.println("a");}
                               else if (totalnilaipeminat >=65){System.out.println("b");}
                               else if (totalnilaipeminat >=45){System.out.println("c");}
                               else {System.out.println("anda tidak lulus");}
                              break;
                  default : System.out.println("pilihan tidak tersedia");
   }     
    }
}
