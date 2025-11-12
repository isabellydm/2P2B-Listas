import java.util.Scanner;

public class Exemplo_de_matriz {
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);

        double alturas_aluno[][] = new double[2][3];

        //Preenchendo Matriz: 
        for(int i=0; i < alturas_aluno.length; i++){
            for(int j=0; j < alturas_aluno[i].length; j++){
                System.out.println("Valor para ["+ i + "]" + "["+ j +"]: ");
                alturas_aluno[i][j] = s.nextDouble();
            }
        }

        //Imprimindo Matriz
        for(int i=0; i < alturas_aluno.length; i++){
            for(int j=0; j < alturas_aluno[i].length; j++){
                System.out.println("["+ i +"]" + "["+ j +"]= " + alturas_aluno[i][j] + " ");
            }
            System.out.println();
        }
    }
}