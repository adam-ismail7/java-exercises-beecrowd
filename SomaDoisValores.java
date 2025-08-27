import java.io.IOException;
import java.util.Scanner;

public class SomaDoisValores {
    public static void main (String [] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite os valores de A e B: ");

        int A = sc.nextInt();
        int B = sc.nextInt();
        int soma = A + B;
        System.out.println("X = " + soma);

        sc.close();
    }
}