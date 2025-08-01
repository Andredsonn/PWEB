import java.util.Scanner;

public class Media {

    public static void main(String[] args) {
        //entrada, saída e processamento

        // Declarar um objeto para entrada
        Scanner leitor = new Scanner(System.in);

        // declaração de variável
        double n1, n2, res;
        String nomeAluno;

        //saída
        System.out.println("Digite nome do aluno: ");
        nomeAluno = leitor.nextLine();
        System.out.println("Digite primeiro número: ");
        n1 = leitor.nextDouble();
        System.out.println("Digite segundo número: ");
        n2 = leitor.nextDouble();

        res = (n1+n2)/2;
        System.out.println("Resultado = "+res);
    }
}
