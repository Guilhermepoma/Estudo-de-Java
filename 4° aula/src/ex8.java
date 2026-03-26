import java.util.Scanner;

public class ex8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do aluno: ");
        String nome = sc.nextLine();

        System.out.print("Disciplina: ");
        String disciplina = sc.nextLine();

        System.out.print("Quantas notas: ");
        int qtd = sc.nextInt();

        int i = 1;
        double soma = 0;

        do {
            System.out.print("Digite a nota " + i + ": ");
            soma += sc.nextDouble();
            i++;
        } while (i <= qtd);

        double media = soma / qtd;

        System.out.println("Aluno: " + nome);
        System.out.println("Disciplina: " + disciplina);
        System.out.println("Média: " + media);
    }
}