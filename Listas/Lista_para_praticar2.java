import java.util.Random;
import java.util.Scanner;

public class Lista_para_praticar2 {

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
                case 8:
                    ex_08();
                    break;
                case 9:
                    ex_09();
                    break;
                case 10:
                    ex_10();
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

    /*
     * 1.Crie uma função chamada divisão, com retorno real e que receba dois valores
     * por parâmetros.
     * Se o divisor for igual a 0, ela deve retornar 0. Se não, deve retornar a
     * divisão entre eles.
     */

    public static void ex_01() {
        System.out.println("Informe dois valores: ");
        System.out.println("Valor 1: ");
        double valor1 = s.nextDouble();
        System.out.println("Valor 2: ");
        double valor2 = s.nextDouble();

        double retorno = divisao(valor1, valor2);
        System.out.println("O resultado é: " + retorno);
    }

    public static double divisao(double valor1, double valor2) {
            if(valor2 == 0){
                return 0;
            } else {
                return valor1 / valor2;
            }
        }

    /*
     * 2.Crie uma função chamada imprime_vetor_int.
     * Que receba um vetor de inteiro por parâmetro e faça a impressão na tela do
     * vetor.
     */

    public static void ex_02() {

    }

    public static int imprime_vetor_int(int[] vetor)

    /*
     * 3.Crie uma função chamada imprime_vetor_string
     * Que receba uma matriz de String por parâmetro e imprima os valores em tela.
     */

    public static void ex_03() {

    }

    /*
     * 4. Crie uma função chama ordena_vetor
     * Que receba um vetor de inteiros e retorne um vetor de inteiros em ordem
     * crecente.
     */

    public static void ex_04() {

    }

    /*
     * 5.Crie uma função que receba uma matriz e escreva na tela a soma de cada
     * linha da mesma.
     */

    public static void ex_05() {

    }

    /*
     * 6.Crie uma função que receba uma matriz e escreva na tela a soma de cada
     * coluna da mesma.
     * 
     */

    public static void ex_06() {

    }

    /*
     * 7.Crie uma função que peça um nome de um produto ao usuário.
     * Verifique se esse nome possui ao menos 10 caracteres.
     * E retorne o nome somente se o nome for valido.
     */

    public static void ex_07() {

    }

    /*
     * 8.Faça uma função que receba um código NCM (Nome comum do Mercosul).
     * E retorne se ele é relacionado a informática (computadores, equipamentos de
     * informática, smartphones, equipamentos de rede).
     * Consulte mais sobre link. sou um contador (tem o curso de ciências contábeis
     * na universidade).
     */

    public static void ex_08() {

    }

    /*
     * 9.Crie uma função que receba um um nome e o ano de nascimento de uma pessoa.
     * Se o ano de nascimento for um número primo, troque as letras ‘A’ por ‘@’ e as
     * letras ‘E’ por ‘!’.
     * Senao, troque as letras ‘E’ por ‘#’ e as letras ‘O’ por ‘*’ .
     */

    public static void ex_09() {

    }

    /*
     * 10.Crie uma função chamada busca_aluno.
     * Essa função deve receber uma matriz de String com nomes completos de alunos
     * na primeira coluna e o RA na segunda coluna, e um texto.
     * A função deve buscar se existe algum aluno com parte do nome informada no
     * texto.
     * Deve-se retornar uma matriz com os alunos encontrados.
     * Depois, faça a impressão da matriz utilizando a função imprime_matriz já
     * criada.
     */

    public static void ex_10() {

    }
}

