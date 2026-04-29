import java.util.Scanner;

public class Euclides {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite o primeiro número'");
        int num01 = leia.nextInt();

        System.out.println("Digite o segundo número'");
        int num02 = leia.nextInt();

        if (num01 > num02) {
            int aux = num01;
            num01 = num02;
            num02 = aux;
        }

        int a = num01;
        int b = num02;
        int resto ;

        while (b != 0) {
            resto = a % b;
            a = b;
            b = resto;
        }

        System.out.println("O MDC é " + a);
    }
}
