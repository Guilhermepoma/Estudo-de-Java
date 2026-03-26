import java.util.Scanner;

public class ex13 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {

            System.out.print("Nome: ");
            String nome = sc.next();

            System.out.print("Salário: ");
            double salario = sc.nextDouble();

            double bonus = salario * 0.10;
            double finalSalario = salario + bonus;

            System.out.println("Salário final de " + nome + ": " + finalSalario);
        }
    }
}