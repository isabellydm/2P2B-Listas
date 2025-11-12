import java.util.Scanner;

public class Lista_para_praticar3 {

    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        ex_01();
        ex_02();
        ex_03();
        ex_04();
        ex_05();
        ex_06();
        ex_07();
    }

    /*
     * 1. Declare um vetor do tipo real, com 4 posições.
     * Peça as notas dos 4 bimestres de um aluno e no final calcule a média.
     */
    public static void ex_01() {

        double notas[] = new double[4];

        // Preencher o vetor manualmente
        notas[0] = pedir_numero_double();
        notas[1] = pedir_numero_double();
        notas[2] = pedir_numero_double();
        notas[3] = pedir_numero_double();

        // Exibir valores do vetor manualmente
        System.out.println("Nota 1: " + notas[0]);
        System.out.println("Nota 2: " + notas[1]);
        System.out.println("Nota 3: " + notas[2]);
        System.out.println("Nota 4: " + notas[3]);

        // Preencher com o vetor for
        for (int i = 0; i < notas.length; i++) {
            notas[i] = pedir_numero_double();
        }

        // Exibir valores do vetor for
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }

        // Calcular média das notas
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i]; // adiciona cada nota à soma
        }

        double media = soma / notas.length;

        // Exibir a média final
        System.out.println("Média final: " + media);
    }

    public static double pedir_numero_double() {
        System.out.println("Informe um número (real): ");
        return s.nextDouble();
    }

    /*
     * 2. Declare um vetor do tipo real de 10 posições.
     * Peça as notas de 10 alunos da disciplina de algoritmos.
     * Insira no vetor e depois exiba a média da sala, a menor e a maior nota.
     */

    public static void ex_02() {

        double notas[] = new double[10];

    }

    /*
     * 3. Declare um vetor de texto/cadeia com 5 elementos.
     * Solicite 5 nomes ao usuário e salve no vetor.
     * Depois imprima os nomes informados na ordem informada.
     */

    public static void ex_03() {

    }

    /*
     * 4. Crie dois vetores de 8 posições para armazenar números inteiros.
     * Agora crie um terceiro do mesmo tamanho
     * Armaze em cada posição a multiplicação dos valores armazenados nas mesma
     * posição nos dois primeiros.
     */

    public static void ex_04() {

    }

    /*
     * 5. Peça ao usuário quantos nomes de frutas ele deseja informar.
     * Crie um vetor, peça ao usuário uma a uma e armazene em cada posição as
     * palavras informadas.
     * Depois, exiba na tela as frutas informadas e quantos caracteres (letras) tem
     * cada nome.
     */

    public static void ex_05() {

    }

    /*
     * 6. Peça ao usuário quantos preços ele deseja informar.
     * Crie um vetor, peça ao usuario os preços e armazene em cada posição.
     * Depois exiba: O Menor, o Maior e a média dos preços.
     */

    public static void ex_06() {

    }

    /*
     * 7. Crie um vetor com 50 posições de número inteiros e preencha-o
     * automaticamente com números entre 1 e 100.
     * Depois peço um numero ao usuário e verifique se esse número esta presente no
     * Vetor.
     * Caso sim, exiba “Esta Presente” caso não, “Não esta presente”.
     */

    public static void ex_07() {

    }
}
