
import java.util.Random;
import java.util.Scanner;

public class Exemplo_random {

    Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        ex_04();
    }

    public static void ex_04() {
        /*
         * Lista para praticar
         * 4. Crie dois vetores de 8 posições para armazenasr números inteiros.
         * Agora crie um terceiro do mesmo tamanho.
         * Armazene cada posição e multiplicação dos valores armazenados na mesma
         * posição dos dois primeiros.
         */
        int tamanho = 10;
        int[] numA = new int[tamanho];
        int[] numB = new int[tamanho];
        int[] mult = new int[tamanho];

        numA = preenche_vetor_int(tamanho);
        numB = preenche_vetor_int(tamanho);

        imprime_vetor(numA);
        imprime_vetor(numB);

        for (int i = 0; i < tamanho; i++) {
            mult[i] = numA[i] * numB[i];
        }
    }

    public static int[] preenche_vetor_int(int tamanho) {

        int[] vetor = new int[tamanho];
        Random r = new Random(); // Variável para gerar números aleatórios.

        // Passar todas as posições pro vetor
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = r.nextInt(0, 100); // Preenchendo o vetor com números aleatórios.
        }
        return vetor;

    }

    public static void imprime_vetor(int[] vetor) {
        System.out.println("Valor do vetor: ");
        for (int i = 0; i < vetor.length; i++) {
            if (i == vetor.length - 1)
                System.out.println(vetor[i]);
            else
                System.out.print(vetor[i] + "-");
        }
        System.out.println();

    }
}