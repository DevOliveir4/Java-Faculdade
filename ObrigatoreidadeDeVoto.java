import java.util.Scanner;

public class ObrigatoreidadeDeVoto {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Qual sua idade?");
        int idade = leia.nextInt();

        if (idade < 15) {
            System.out.println("Você não pode votar.");
        } else if (idade < 18 || idade > 64) {
            System.out.println("Você pode votar mas não tem obrigação.");
        } else {
            System.out.println("Você DEVE votar.");
        }
    }
}
