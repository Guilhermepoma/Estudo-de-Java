import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número:");
        float num = sc.nextFloat();

        int i = 0;
        float resultado;

        while (i <= 10) {
            resultado = num * i;
            System.out.println(num + " + " + i + " = " + resultado);
            i++;
        }
    }
}