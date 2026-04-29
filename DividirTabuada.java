import java.util.Scanner;
public class DividirTabuada {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite um número");
        int num = leia.nextInt();
        num -= 1;
        int aux = num;

        for(int i = 1; i <= aux; i++) {
            System.out.println("Tabuada de " + num);
            for(int j = 1; j < 10; j++) {
                System.out.println(num + " / " + j + " = " + (num / j) + " com resto: " + (num % j));
            }
            num -= 1;
            System.out.println("");
        }
        leia.close();
    }
}
