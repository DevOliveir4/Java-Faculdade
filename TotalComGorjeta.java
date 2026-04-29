import java.util.Scanner;

public class TotalComGorjeta {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Qual o valor da sua comanda?");
        double conta = leia.nextDouble();

        double gorjeta = conta * 0.1;

        double contaTotal = conta + gorjeta;

        System.out.printf("A conta com a taxa do garçom ficou R$ %.2f%n", contaTotal);

        leia.close();

    }
}
