import java.util.Scanner;

public class Credito {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Qual seu saldo médio?");
        double saldoMedio = leia.nextDouble();

        while (saldoMedio < 0) {
            System.out.println("Digite um saldo válido");
            saldoMedio =leia.nextDouble();
        }

        if(saldoMedio >= 0 && saldoMedio <= 200) {
            System.out.println("Sem crédito.");
        } else if (saldoMedio > 200 && saldoMedio <= 400) {
            System.out.println("Seu crédito é de R$" + saldoMedio * 0.2);
        } else if (saldoMedio > 400 && saldoMedio <= 600) {
            System.out.println("Seu crédito é de R$" + saldoMedio * 0.3);
        } else if (saldoMedio > 600) {
            System.out.println("Seu crédito é de R$" + saldoMedio * 0.4);
        }
    }
}
