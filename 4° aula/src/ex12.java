import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do cliente: ");
        String cliente = sc.next();

        double total = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.print("Produto: ");
            String nome = sc.next();

            System.out.print("Quantidade: ");
            int qtd = sc.nextInt();

            System.out.print("Preço: ");
            double preco = sc.nextDouble();

            total += qtd * preco;
        }

        System.out.println("Cliente: " + cliente);
        System.out.println("Total da compra: " + total);
    }
}