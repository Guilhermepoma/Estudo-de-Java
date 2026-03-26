import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {

            System.out.print("Nome do aluno: ");
            String nome = sc.next();

            double soma = 0;

            for (int j = 1; j <= 3; j++) {
                System.out.print("Nota " + j + ": ");
                soma += sc.nextDouble();
            }

            System.out.println("Média de " + nome + ": " + (soma / 3));
        }
    }
}