import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double soma = 0;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Nome do funcionário: ");
            String nome = sc.next();

            System.out.print("Salário: ");
            double salario = sc.nextDouble();

            soma += salario;
        }

        System.out.println("Total salários: " + soma);
        System.out.println("Média salarial: " + (soma / 3));
    }
}