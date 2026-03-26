import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o lado 1: ");
        int lado1 = sc.nextInt();

        System.out.println("Digite o lado 2: ");
        int lado2 = sc.nextInt();

        System.out.println("Digite o lado 3: ");
        int lado3 = sc.nextInt();

        if (lado1 < lado2 + lado3 && lado2 < lado1 + lado3 && lado3 < lado1 + lado2) {
            System.out.println("Os lados formam um triangulo");
        } else {
            System.out.println("Os lados não formam um triangulo");
        }

    }
}
