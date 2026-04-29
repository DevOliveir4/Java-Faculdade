import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        int somaIdadeTerror = 0;
        int qtdTerror = 0;

        int totalHomens = 0;
        int homensAcao = 0;

        int homensComedia = 0;
        int mulheresComedia = 0;

        int idadeMinima = Integer.MAX_VALUE;
        int idadeMaxima = Integer.MIN_VALUE;

        int totalEntrevistados = 0;

        System.out.println("--- PESQUISA DE SATISFAÇÃO DO CINEMA ---");
        System.out.print("Digite a idade (ou -1 para encerrar): ");
        int idade = leia.nextInt();

        while (idade != -1) {
            totalEntrevistados++;

            if (idade < idadeMinima) idadeMinima = idade;
            if (idade > idadeMaxima) idadeMaxima = idade;

            System.out.print("Digite o sexo (M/F): ");
            char sexo = leia.next().toUpperCase().charAt(0);

            System.out.println("Preferência de Gênero: [1] Comédia | [2] Terror | [3] Ação");
            System.out.print("Escolha: ");
            int genero = leia.nextInt();

            if (genero == 2) {
                somaIdadeTerror += idade;
                qtdTerror++;
            }

            if (sexo == 'M') {
                totalHomens++;
                if (genero == 3) homensAcao++;
                if (genero == 1) homensComedia++;
            } else if (sexo == 'F') {
                if (genero == 1) mulheresComedia++;
            }

            System.out.println("----------------------------------------");
            System.out.print("Digite a idade do PRÓXIMO cliente (ou -1 para encerrar): ");
            idade = leia.nextInt();
        }

        //
        System.out.println("\n========= RESULTADOS DA PESQUISA =========");

        if (totalEntrevistados == 0) {
            System.out.println("Nenhum dado foi inserido no sistema.");
        } else {

            if (qtdTerror > 0) {
                double mediaTerror = (double) somaIdadeTerror / qtdTerror;
                System.out.printf("a) Média de idade (Terror): %.1f anos\n", mediaTerror);
            } else {
                System.out.println("a) Ninguém escolheu filmes de Terror.");
            }


            if (totalHomens > 0) {
                double percHomensAcao = ((double) homensAcao / totalHomens) * 100;
                System.out.printf("b) Percentual de homens que preferem Ação: %.1f%%\n", percHomensAcao);
            } else {
                System.out.println("b) Nenhum homem participou da pesquisa.");
            }


            System.out.print("c) Preferência por Comédia: ");
            if (homensComedia > mulheresComedia) {
                System.out.println("Mais HOMENS preferem comédia.");
            } else if (mulheresComedia > homensComedia) {
                System.out.println("Mais MULHERES preferem comédia.");
            } else if (homensComedia > 0) {
                System.out.println("Empate. O mesmo número de homens e mulheres prefere comédia.");
            } else {
                System.out.println("Ninguém escolheu filmes de Comédia.");
            }


            System.out.println("d) A faixa etária dos frequentadores é de " + idadeMinima + " a " + idadeMaxima + " anos.");
        }

        leia.close();
    }
}