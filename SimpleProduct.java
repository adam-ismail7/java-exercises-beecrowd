import java.util.Scanner;
import java.io.IOException;

public class SimpleProduct {
    public static void main (String [] args) throws IOException {
        Scanner sc = new Scanner (System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int prod = A * B;
        System.out.println("PROD = " + prod);
        sc.close();
    }
}
