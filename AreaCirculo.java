import java.util.Scanner;

public class AreaCirculo {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        double R = sc.nextDouble();
        double n = 3.14159;
        double A = (n * (R*R));
        System.out.printf("%,4f%e", A);
        sc.close();
    }
}

