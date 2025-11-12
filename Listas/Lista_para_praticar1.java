
import java.util.Random;
import java.util.Scanner;

public class Lista_para_praticar1 {

    static Scanner s = new Scanner(System.in);
    Random r = new Random();

    public static void main(String[] args) {

        int exercicio;

        do {
            System.out.println("\nQual o número do exercício que você deseja visualizar? (Digite 0 para encerrar)");
            exercicio = s.nextInt();

            switch (exercicio) {
                case 1:
                    ex_01();
                    break;
                case 2:
                    ex_02();
                    break;
                case 3:
                    ex_03();
                    break;
                case 4:
                    ex_04();
                    break;
                case 5:
                    ex_05();
                    break;
                case 6:
                    ex_06();
                    break;
                case 7:
                    ex_07();
                    break;
                case 0:
                    System.out.println("Programa encerrado!");
                    break;
                default:
                    System.out.println("Opção inválida! Digite um número entre 0 e 7.");
                    break;
            }
        } while (exercicio != 0);

        s.close();
    }

    // public static int retornar_numero() {
    // System.out.println("Informe um número: "); //Peco o numero
    // int numero;
    // numero = s.nextInt();
    // return numero; //retorno o numero
    // }

    /*
     * 1. Crie uma função chamada calculo, com retorno double/real e que receba dois
     * parâmetros double/real.
     * Quando num1 for maior que num2, ela deve retornar a multiplicação dos dois.
     * Quando o num1 for menor que num2, deve-se retornar a divisão entre os dois.
     * Quando eles forem iguais, deve-se retornar a soma deles.
     */
    public static void ex_01() {
        System.out.println("Digite o primeiro número: ");
        double num1 = s.nextDouble();

        System.out.println("Digite o segundo número: ");
        double num2 = s.nextDouble();

        double resultado = calculo(num1, num2);

        System.out.println("O resultado da operação é: " + resultado);
    }

    public static double calculo(double num1, double num2) {
        if (num1 > num2) {
            return num1 * num2;
        } else if (num1 < num2) {
            return num1 / num2;
        } else {
            return num1 + num2;
        }
    }

    /*
     * 2. Crie uma função chamada solicita_texto que peça ao usuário uma String e
     * retorne o valor informado
     * Desde que tenha mais do que 5 caracteres.
     * Caso o texto tenha menos caracteres, informe “Palavra muito pequena”.
     * Depois, no corpo do programa crie um vetor de 5 posições de Strings chamado
     * frutas e use a função para preenchê-lo.
     */
    public static void ex_02() {

        String frutas[] = new String[4];
        String palavra;

        for (int i = 0; i < frutas.length; i++) {
            System.out.println("Digite uma palavra: ");
            palavra_usuario = s.next();

            if (palavra_usuario.length() > 5) {
                System.out.println(palavra_usuario);
                // palavras
            }
        }

    }

    public static String solicita_texto() {
        System.out.println("Informe uma palavra!");
        String palavra = s.next();

        if (palavra.length() > 5) {
            return palavra;
        } else {
            System.out.println("Palavra muito pequena!");
            return null;
        }
    }

    /*
     * 3. Crie uma função que peça ao usuário um número e retorne o número
     * informado.
     * Ela deve validar se ele é maior que 0 e menor que 1.000.
     * Caso não seja, informe número inválido.
     * No corpo do programa, crie um vetor de 10 posições de inteiros e para
     * preencher o vetor, chame a função criada anteriormente.
     * No final, exiba os números informados pelo usuário.
     */
    public static void ex_03() {
        int numero; // para armazenar o que o usuario ira digitar

        int vetor[] = new int[9]; // vetor

        for (int i = 0; i < vetor.length; i++) { // loop que ira ficar pedindo para o usuario informar um numero
            numero = retornar_numero(); // pedi pro usuario
            if (numero > 0 && numero < 1000) { // verifico se o numero é valido //se sim
                vetor[i] = numero;// atribuo o numero à posicao do vetor [i] é o meu indice. na primeira vez ele é
                // zero, na segunda é um e assim por diante. assim como o vetor
            } else { // se o numero for invalido
                System.out.println("Número inválido!"); // aviso o usuário
            }
        }

        for (int i = 0; i < vetor.length; i++) {// loop que apenas printa o vetor. percorre a lista e para cada posicao,
            // exibe na tela a mensagem
            System.out.println("Números informados: " + vetor[i]);
        }
    }

    public static int retornar_numero() {
        System.out.println("Informe um número: "); // Peco o numero
        return s.nextInt(); // retorno o numero

    }

    /*
     * 4. Crie uma função chamada par_impar() que receba um número inteiro e retorne
     * um texto informando se ele é par ou ímpar.
     * Depois, no corpo do programa crie um vetor de 20 posições e preencha-o com
     * números aleatórios.
     * Depois, use a função par_impar() para verificar e exibir cada posição, número
     * e se ele é par ou ímpar.
     */
    public static void ex_04() {
        int[] vetor = preencher_vetor_automaticamente(19);

        for (int i = 0; i < vetor.length; i++) {
            System.out.println("Posição " + i + " | Número: " + vetor[i] + " | " + par_impar(vetor[i]));
        }

    }

    public static String par_impar(int numero) {
        System.out.println("Informe um número inteiro: ");
        if (numero % 2 == 0) {
            return "Par";
        } else {
            return "Ímpar";
        }
    }

    public static int[] preencher_vetor_automaticamente(int vt) {
        int[] vetor = new int[vt];
        Random r = new Random();

        for (int i = 0; i < vt; i++) {
            vetor[i] = r.nextInt();
        }
        return vetor;
    }

    /*
     * 5.Crie uma função maior que receba dois número inteiros por parâmetro.
     * E retorne o maior deles.
     */
    public static void ex_05() {
        System.out.println("Informe o 1° número: ");
        int num1 = s.nextInt();
        System.out.println("Informe o 2° número: ");
        int num2 = s.nextInt();
        int resultado = maior(num1, num2);
        System.out.println("O maior número é: " + resultado);
    }

    public static int maior(int num1, int num2) {
        if (num1 > num2) {
            return num1;
        }
        if (num2 > num1) {
            return num2;
        } else {
            System.out.println("Os números são iguais!");
            return num1;
        }
    }

    /*
     * 6. Crie uma função menor que receba dois números inteiros por parâmetro.
     * E retorne o menor deles.
     */
    public static void ex_06() {
        System.out.println("Informe o 1° número: ");
        int num1 = s.nextInt();
        System.out.println("Informe o 2° número: ");
        int num2 = s.nextInt();
        int resultado = menor(num1, num2);
        System.out.println("O menor número é: " + resultado);
    }

    public static int menor(int num1, int num2) {
        if (num1 < num2) {
            return num1;
        }
        if (num2 < num1) {
            return num2;
        } else {
            System.out.println("Os números são iguais!");
            return num1;
        }
    }

    /*
     * 7. Crie uma função resultado_aluno que receba 3 notas de um aluno.
     * (nota 1º prova, nota 2ª prova e nota prova substitutiva).
     * E retorne o resultado.
     * Lembrando que a média final deve ser calculada entre as duas maiores notas.
     */
    public static void ex_07() {
        System.out.println("Informe a seguir as notas das provas");
        System.out.println("Nota da primeira prova: ");
        double nota1 = s.nextDouble();
        System.out.println("Nota da segunda prova: ");
        double nota2 = s.nextDouble();
        System.out.println("Nota da prova substituitiva: ");
        double nota_substituitiva = s.nextDouble();
        double media = resultado_aluno(nota1, nota2, nota_substituitiva);
        System.out.println("O resultado da media final é: " + media);
    }

    public static double resultado_aluno(double nota1, double nota2, double nota_substituitiva) {
        double soma;
        if (nota1 <= nota2 && nota1 <= nota_substituitiva) {
            soma = nota2 + nota_substituitiva;
        }
        if (nota2 <= nota1 && nota2 <= nota_substituitiva) {
            soma = nota1 + nota_substituitiva;
        } else {
            soma = nota1 + nota2;
        }

        double media = soma / 2.0;
        return media;
    }
}
