import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.print("Digite um número entre 1 e 50: ");
        numero = sc.nextInt();

        while (numero >= 1 && numero <= 50) {
            System.out.println("Número válido!");

            System.out.print("Digite outro número: ");
            numero = sc.nextInt();
        }

        System.out.println("Número inválido. Programa encerrado.");
    }
}