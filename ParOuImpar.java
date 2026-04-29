import java.util.Scanner;

public class ParOuImpar {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite um número.");
        int num = leia.nextInt();

        while (num == 0) {
            System.out.println("Digite um número diferente de zero.");
            num = leia.nextInt();
        }

        if (num >= 1) {
            if (num % 2 == 0) {
                System.out.println("Seu número é par e positivo.");
            } else {
                System.out.println("Seu número é impar e positivo.");
            }
        } else {
            if (num % 2 == 0) {
                System.out.println("Seu número é par e negativo.");
            } else {
                System.out.println("Seu número é impar e negativo.");
            }
        }
    }
}
