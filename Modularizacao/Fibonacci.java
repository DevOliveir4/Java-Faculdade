package Modularizacao;
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite um número");
        int numero = leia.nextInt();

        long termoSeq = seqFibonacci(numero);

        System.out.println("O termo " + numero + " da sequencia de fibonacci é " + termoSeq);

    }

    public static long seqFibonacci(int numN) {
        if(numN ==1 || numN ==2) {
            return 1;
        }

        long a = 1;
        long b = 1;
        long soma = 0;

        for(int i = 3; i <= numN; i++) {
           soma = a + b;
           a = b;
           b = soma;
        }
        return soma;
    }
}
