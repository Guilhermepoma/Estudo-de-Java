/*
9. Cadastro de Nota Escolar - Peça ao usuário digitar nome aluno e uma nota de 0 a 10.
•	Se menor que 0 ou maior que 10 → inválida
•	Se entre 0 e 10 → válida
•	Mostrar a situação.
*/
import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = sc.nextLine();

        System.out.print("Digite a nota (0 a 10): ");
        double nota = sc.nextDouble();

        if (nota < 0 || nota > 10) {
            System.out.println("Nota inválida");
        } else {
            System.out.println("Aluno: " + nome);
            System.out.println("Nota: " + nota);
        }
    }
}