import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if (num >= 7) {
            System.out.println("Aprovado");
        } else if (num >= 5 && num < 6.9) {
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");
        }
    }
}
