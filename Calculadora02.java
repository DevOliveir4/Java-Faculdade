import java.util.Scanner;

public class Calculadora02 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        int result = 0;
        int ope = 1;

        while (ope != 6) {

            System.out.println("Escreva o primeiro número.");
            int num1 = leia.nextInt();

            System.out.println("Escreva o segundo número.");
            int num2 = leia.nextInt();

            System.out.println("Qual operação você deseja fazer?");
            System.out.println("1 – Soma");
            System.out.println("2 – Subtração");
            System.out.println("3 – Multiplicação");
            System.out.println("4 – Divisão");
            System.out.println("5 – Trocar valores");
            System.out.println("6 – Sair");
            ope = leia.nextInt();

            while (ope == 5) {
                System.out.println("Escreva o primeiro número.");
                num1 = leia.nextInt();

                System.out.println("Escreva o segundo número.");
                num2 = leia.nextInt();

                System.out.println("Qual operação você deseja fazer?");
                System.out.println("1 – Soma");
                System.out.println("2 – Subtração");
                System.out.println("3 – Multiplicação");
                System.out.println("4 – Divisão");
                System.out.println("5 – Trocar valores");
                System.out.println("6 – Sair");
                ope = leia.nextInt();
            }

            if (ope == 1) {
                result = num1 + num2;
            } else if (ope == 2) {
                result = num1 - num2;
            } else if (ope == 3) {
                result = num1 * num2;
            } else if (ope == 4) {
                result = num1 / num2;
            } else if (ope < 6) {
                System.out.println("Operação inválida");
            }

            if (ope != 6) {
                System.out.println("O resultado da operação é : " + result);
            }
        }
    }
}
