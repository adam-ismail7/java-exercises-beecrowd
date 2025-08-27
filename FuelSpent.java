import java.util.Scanner;
import java.io.IOException;

public class FuelSpent {
    public static void main (String [] args) throws IOException {
        Scanner sc = new Scanner (System.in);

        int hours = sc.nextInt();
        int avgspd = sc.nextInt();
        int km = hours * avgspd;
        double gasolina_necessaria = (km/12.0);
        
        System.out.printf("%.3f", gasolina_necessaria);


        // horas * km/horas = km
        //12km/litro
        //objetivo; quantos L de gasolina preciso pra fazer 

        sc.close();
    }
}
