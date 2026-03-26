import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int i = 1;
        double nota, soma = 0;

        while (i <= 4) {
            System.out.print("Digite a nota " + i + ": ");
            nota = sc.nextDouble();

            soma = soma + nota;
            i++;
        }

        double media = soma / 4;

        System.out.println("Média final: " + media);
    }
}