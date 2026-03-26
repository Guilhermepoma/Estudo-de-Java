import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        int i = 1;
        int fatorial = 1;

        do {
            fatorial *= i;
            i++;
        } while (i <= num);

        System.out.println("Fatorial: " + fatorial);
    }
}