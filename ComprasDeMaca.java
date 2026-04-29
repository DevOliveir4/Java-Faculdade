import java.util.Scanner;

public class ComprasDeMaca {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Quantas maçãs você quer comprar?");
        int qtdApple = leia.nextInt();
        double amountUndApple;

        if (qtdApple <12) {
            amountUndApple = 0.30;
        } else {
            amountUndApple = 0.25;
        }

        double totalAmount = amountUndApple * qtdApple;

        System.out.println("O valor da sua compra é R$" + totalAmount);


    }
}
