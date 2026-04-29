import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite um número");
        int num = leia.nextInt();

        for(int i = 0; i <= 10; i++) {
            System.out.println(num + " X " + i + " = " + (num * i));
        }

        leia.close();
    }
}
