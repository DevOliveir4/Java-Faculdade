package Modularizacao;
import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        char verif;

        do {
            System.out.println("Você quer ver a tabuada? 's'/'n'");
            verif = leia.next().charAt(0);

            while(verif != 's' && verif != 'n'){
                System.out.println("Digite um valor válido! 's' / 'n'");
                verif = leia.next().charAt(0);
            }

            if(verif == 's') {
                int num;
                do  {
                    System.out.println("Digite um numero maior que 1 e menor que 11");
                    num = leia.nextInt();

                } while (num <= 1 || num >= 11);

                exibeTabu(num);
            }
        } while (verif == 's');
    }

    public static void exibeTabu(int num) {
        for(int i = 0; i <= 10; i ++) {
            System.out.println(i + " x " + num + " = " + (i * num));
        }
    }
}
