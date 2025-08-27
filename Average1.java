import java.util.Scanner;
import java.io.IOException;

public class Average1 {
    public static void main (String [] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        double A = Math.round(sc.nextDouble() * 10.0) / 10.0;
        double B = Math.round(sc.nextDouble() * 10.0) / 10.0;
        double media = (3.5*A+7.5*B)/11;
        sc.close();
        System.out.printf("MEDIA = %.5f%n", media);

    }
}
