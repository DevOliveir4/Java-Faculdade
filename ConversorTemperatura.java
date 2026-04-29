import java.util.Scanner;
import java.util.Locale;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner escreva = new Scanner(System.in);

        System.out.println("Escreva a temperatura em graus Celsius:");
        double celsius = escreva.nextDouble();

        double fahrenhit = ((9.0* celsius) +160.0) / 5.0;
        System.out.println("A temperatura em fahrenhit é " + fahrenhit);

        escreva.close();
    }
}
