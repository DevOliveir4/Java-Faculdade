package Modularizacao;
import java.util.Scanner;

public class SomaPrimos {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite um número");
        int num = leia.nextInt();

        int somaPrimos = somadorPrimos(num);

        System.out.println("a soma dos " + num + " primeiros números primos é: " + somaPrimos);


    }

    public static boolean ehPrimo(int a) {
        if (a <= 1) {
            return false;
        }
        for(int i = 2; i < a; i++) {
            if (a % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int somadorPrimos(int n) {
        int contador = 1;
        int somaPrimos = 0;

        for(int i = 1; contador <= n; i++) {
            if (ehPrimo(i)) {
                somaPrimos += i;
                contador++;
            }
        }
        return somaPrimos;
    }
}
