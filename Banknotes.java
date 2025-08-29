import java.util.Scanner;
import java.io.IOException;

public class Banknotes {
    public static void main (String [] args) throws IOException {
        Scanner sc = new Scanner (System.in);
        int num1 = sc.nextInt();
        if (num1 <= 0) {
            throw new IllegalArgumentException("Erro: o valor de N é menor que 0");
        }
        if (num1 >= 1000000) {
            throw new IllegalArgumentException("Erro: o valor de N é maior ou igual a 1000000");
        }
        else {
int valor = num1;

// notas de 100
int notas100 = valor / 100;
int resto = valor % 100;

// notas de 50
int notas50 = resto / 50;
resto = resto % 50;

// notas de 20
int notas20 = resto / 20;
resto = resto % 20;

// notas de 10
int notas10 = resto / 10;
resto = resto % 10;

// notas de 5
int notas5 = resto / 5;
resto = resto % 5;

// notas de 2
int notas2 = resto / 2;
resto = resto % 2;

// notas de 1
int notas1 = resto / 1;
resto = resto % 1;

System.out.printf(notas100+" nota(s) de R$ 100,00"+"\n"+notas50+" nota(s) de R$ 50,00"+"\n"+notas20+" nota(s) de R$ 20,00"+"\n"+notas10+" nota(s) de R$ 10,00"+"\n"+notas5+" nota(s) de R$ 5,00"+"\n"+notas2+" nota(s) de R$ 2,00"+"\n"+notas1+" nota(s) de R$ 1,00");
sc.close();
        }

       
    }
}
