import java.util.*;
import java.io.IOException;

public class Salary {
    public static void main (String [] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        int worked_hours = sc.nextInt();
        double salario_hora = sc.nextDouble();
        double salario = worked_hours*salario_hora;

        System.out.println("NUMBER = " + number);
        System.out.printf("SALARY = U$ %.2f\n", salario);


        sc.close();
    }
}