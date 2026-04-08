import java.util.Scanner;

public class LabKomdas{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
    
    //data field jaket
    final int hargaA = 100000;
    final int hargaB = 125000;
    final int hargaC = 175000;

    System.out.println("Daftar jaket \n1. A \n2. B \n3.C");
    System.out.println("(1,2,3) >> ");
    int jaketBeli = input.nextInt();
    input.nextLine();

    System.out.println("Jumlah beli >>");
    int jumlahBeli = input.nextInt();
    input.nextLine();

    switch(jaketBeli){
        case 1 : 
        if(jumlahBeli>100){
            int hargaDisc = 95000;
            System.out.println("Harga : " + jumlahBeli*hargaDisc);
        }
        else{
            System.out.println("Harga : " + jumlahBeli*hargaA);
        }
        break;

        case 2 :
        if(jumlahBeli>100){
            int hargaDisc = 125000;
            System.out.println("Harga : " + jumlahBeli*hargaDisc);
        }
        else{
            System.out.println("Harga : " + jumlahBeli*hargaB);
        }
        break;

        case 3 :
        if(jumlahBeli>100){
            int hargaDisc = 160000;
            System.out.println("Harga : " + jumlahBeli*hargaDisc);
        }
        else{
            System.out.println("Harga : " + jumlahBeli*hargaC);
        }
        break;
            
    }
    }
}