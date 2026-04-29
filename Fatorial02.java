import java.util.Scanner;

public class Fatorial02 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite o primeiro número");
        int num01 = leia.nextInt();

        System.out.println("Digite o segundo número");
        int num02 = leia.nextInt();

        while ((num01 <0 || num01 > 20) || (num02 <0 || num02 > 20)) {
            System.out.println("Digite um valores entre 0 e 20");

            System.out.println("Digite o primeiro número");
            num01 = leia.nextInt();

            System.out.println("Digite o segundo número");
            num02 = leia.nextInt();
        }

        if (num01 > num02) {
            int aux = num01;
            num01 = num02;
            num02 = aux;
        }

        long fator = 1;

        for(int i = num01; i <= num02; i++) {
            if(i % 2 == 0) {
                for(int j = 1; j <= i; j++) {
                    fator = fator * j;
                }
                System.out.println("O fator de " + i + " é " + fator);
            }
            fator = 1;
        }

        leia.close();
    }
}
