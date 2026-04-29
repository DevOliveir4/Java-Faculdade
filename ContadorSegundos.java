import java.util.Scanner;

public class ContadorSegundos {
    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        System.out.println("Qual hora do dia estamos?");
        int hours = leia.nextInt();

        System.out.println("Em qual minutos estamos?");
        int min = leia.nextInt();

        System.out.println("Em qual segundos nós estamos?");
        int sec = leia.nextInt();

        if (hours < 24 && min < 60 && sec < 60) {

            int secTotal = ((3600 * hours) + (60 * min) + sec);

            System.out.println("Se passaram " + secTotal + " segundos");

            leia.close();
        } else {
            System.out.println("Horas, minutos ou segundos inválidos. Tente novamente.");
        }


    }
}
