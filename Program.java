import java.lang.Math;

class Operation{

    public static double kurang(double a, double b){
        return a-b;
    }
    public static double jumlah(double a, double b){
        return a+b;
    }

    public double kali(double a, double b){
        return a*b;
    }
    public double bagi(double a, double b){
        return a/b;
    }

    public double Sederhana(double a){
        return Math.round(a);
    }
}

public class Program{
    public static void main(String[] args){
        

        //Menggunakan method static
        System.out.println(Operation.kurang(5.2,3.3));
        System.out.println(Operation.jumlah(2.1,3.2));

        //Menggunakan method non static
        Operation math = new Operation();
        System.out.println(math.kali(4, 3));
        System.out.println(math.bagi(4,2));

        System.out.println(math.Sederhana(4.21));
    }
}