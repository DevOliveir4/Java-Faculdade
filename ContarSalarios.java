import java.util.Scanner;

public class ContarSalarios {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        double salarioMin = 1518.00;
        System.out.println("Qual seu salário atual?");
        double salario = leia.nextDouble();

        double qtdSalario = salario / salarioMin;

        System.out.printf("Você ganha %.2f salários mínimos%n", qtdSalario );

        leia.close();
    }
}
