package Modularizacao;
import java.util.Scanner;

public class MMC {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite o primeiro número");
        int num1 = leia.nextInt();

        System.out.println("Digite o segundo número");
        int num2 = leia.nextInt();

        int result = calcMMC(num1, num2);

        System.out.println("O MMC de " + num1 + " e " + num2 + " é: " + result);
    }

    public static int calcMMC(int a, int b) {
        int mmc = (a * b) / calcMDC(a,b);

        return mmc;
    }



    public static int calcMDC(int a, int b) {
        while(b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }
}
