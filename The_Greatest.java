import java.util.Scanner;
import java.io.IOException;

public class The_Greatest {
    public static void main (String [] args) throws IOException {
        Scanner sc = new Scanner (System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        int greatest = Math.max(num1, Math.max(num2, num3));
        System.out.println(greatest + " eh o maior");

        sc.close();
    }
}
