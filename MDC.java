import java.util.Scanner;


public class MDC {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite o primeiro número'");
        int num01 = leia.nextInt();

        System.out.println("Digite o segundo número'");
        int num02 = leia.nextInt();

        if (num01 > num02) {
            int aux = num01;
            num01 = num02;
            num02 = aux;
        }

        int num01div = 0;
        int num02div = 0;
        int mdc = 0;

        for (int i = 1; i <= num01; i++) {
            if(num01 % i ==0) {
                num01div = i;

                for (int j = 1; j < num02; j++) {
                    if (num02 % j == 0) {
                        num02div = j;

                        if (num01div == num02div) {
                            mdc = num01div;
                        }
                    }
                }
            }
        }


        System.out.println(mdc);
    }
}
