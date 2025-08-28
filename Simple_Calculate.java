import java.io.IOException;
import java.util.Scanner;

public class Simple_Calculate {
    public static void main (String [] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        int quantity = sc.nextInt();
        double preco = sc.nextDouble();
        double pagar = quantity * preco;

        int id2 = sc.nextInt();
        int quantity2 = sc.nextInt();
        double preco2 = sc.nextDouble();
        double pagar2 = quantity2 * preco2;

        double total = pagar + pagar2;

        System.out.printf("VALOR A PAGAR: R$ %.2f" + "", total);
        
        sc.close();
    }
}