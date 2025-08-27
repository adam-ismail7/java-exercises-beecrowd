import java.util.Scanner;
import java.io.IOException;

public class Average2 {
    public static void main (String [] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        double A = Math.round(sc.nextDouble() * 10.0) / 10.0;
        double B = Math.round(sc.nextDouble() * 10.0) / 10.0;
        double C = Math.round(sc.nextDouble() * 10.0) / 10.0;
        double media = (2*A+3*B+5*C)/10;
        sc.close();
        System.out.printf("MEDIA = %.1f%n", media);

    }
}
