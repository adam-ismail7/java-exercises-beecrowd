import java.util.Scanner;

public class AreaCirculo {
    static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        double n = 3.14159;
        double A = (n * (R*R));
        System.out.printf("%.5f", A);
        sc.close();
    }
}

