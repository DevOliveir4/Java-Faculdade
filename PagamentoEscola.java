import java.util.Scanner;

public class PagamentoEscola {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        int valorHora = 0;
        int salario;

        System.out.println("Qual seu nível?(1, 2 ou 3)");
        int nivel = leia.nextInt();

        System.out.println("Quantas Horas voce trabalhou?");
        int horas = leia.nextInt();

        switch(nivel) {
            case 1:
                valorHora = 12;
                break;
            case 2:
                valorHora = 17;
                break;
            case 3:
                valorHora = 25;
                break;
            default:
                System.out.println("Nível Inválido");
                break;
        }

        salario = valorHora * horas;

        System.out.println("Seu salário é de R$" + salario + " Reais.");
    }
}
