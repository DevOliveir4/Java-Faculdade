import java.util.Scanner;

public class Votar {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Qual Seu ano de nascimento?");
        int years = leia.nextInt();
        int actualYears = 2026;

        int age = actualYears - years;

        if(age >= 16 ) {
            System.out.println("Voce pode votar esse ano.");
        } else {
            System.out.println("Você não pode votar esse ano.");
        }

        leia.close();
    }
}
