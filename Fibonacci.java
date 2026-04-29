import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite um número.");
        int num = leia.nextInt();
        int n1 = 1;
        int n2 = 1;

        for(int i = 0; i <= num; i++) {
            System.out.println(n1);

            int prox = n1 + n2;
            n1 = n2;
            n2 = prox;
        }
    }
}
