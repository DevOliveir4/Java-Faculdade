import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite o primeiro lado do triângulo.");
        int n1 = leia.nextInt();

        System.out.println("Digite o segundo lado do triângulo.");
        int n2 = leia.nextInt();

        System.out.println("Digite o terceiro lado do triângulo.");
        int n3 = leia.nextInt();

        if (n1 < n2 + n3 && n2 < n1 + n3 && n3 < n1 + n2) {
            if (n1 == n2 && n2 == n3) {
                System.out.println("Triângulo equilátero.");
            } else if(n1 == n2 || n1 == n3 || n2 == n3) {
                System.out.println("Triângulo isóceles.");
            } else {
                System.out.println("Triângulo escaleno.");
            }
        } else {
            System.out.println("Não é um triângulo.");
        }
    }
}
