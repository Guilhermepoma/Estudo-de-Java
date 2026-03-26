import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int i = 0;
        float numero = 0;
        while (i <= 5) {
            System.out.println("Digite numeros para somar: ");
            float num = sc.nextFloat();
            numero = numero + num;
            i++;
            System.out.println("Numero: " + numero);
        }

    }
}
