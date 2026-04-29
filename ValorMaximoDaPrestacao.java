import java.util.Scanner;

public class ValorMaximoDaPrestacao {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Qual valor do seu salário?");
        double wage = leia.nextDouble();

        System.out.println("Qual valor da prestação");
        double installment = leia.nextDouble();

        if (installment < wage * .3) {
            System.out.println("O empréstimo pode ser concedido");
        } else {
            System.out.println("O empréstimo não pode ser concedido");
        }

        leia.close();
    }
}
