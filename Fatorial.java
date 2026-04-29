import java.util.Scanner;

public class Fatorial {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Escreva um número");
        int num = leia.nextInt();
        long fator = 1;

        while (num < 0 || num > 20) {
            System.out.println("Digite um número entre 0 e 20");
            num = leia.nextInt();
        }


        for(int i = 1; i <= num; i++) {
            fator = fator * i;
        }

        System.out.println("O fatorial de " + num + " é " + fator);

        leia.close();
    }
}
