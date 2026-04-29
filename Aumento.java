import java.util.Scanner;

public class Aumento {
    public static void main(String[] args) {
        Scanner leia  = new Scanner(System.in);

        System.out.println("Qual código do seu cargo?");
        int cargo = leia.nextInt();
        double aumento = 0;

        switch (cargo) {
            case 101:
                aumento = 1.1;
                break;
            case 102:
                aumento = 1.2;
                break;
            case 103:
                aumento = 1.3;
                break;
            default:
                aumento = 1.4;
                break;
        }

        System.out.println("Qual o seu salário?");
        double salario = leia.nextDouble();

        double newSalario = salario * aumento;

        System.out.println("Salário antigo: R$" + salario + ", salário novo: R$" + newSalario);
    }
}
