import java.util.Scanner;

public class Divisores {
    public static void main(String[] args){
        Scanner leia = new Scanner(System.in);

        System.out.println("Qual o primeiro numero?");
        int a = leia.nextInt();

        System.out.println("Qual o segundo numero?");
        int b = leia.nextInt();
        if(b == 0) {
            System.out.println("Erro: Não é possivel dividir por zero");
        } else if (a % b == 0) {
            System.out.println("Os números são divisíveis entre si");
        } else {
            System.out.println("Os números não sao divisíveis");
        }

        leia.close();
    }
}
