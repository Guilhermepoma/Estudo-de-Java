import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double totalCompra = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.print("Produto: ");
            String nome = sc.next();

            System.out.print("Quantidade: ");
            int qtd = sc.nextInt();

            System.out.print("Preço: ");
            double preco = sc.nextDouble();

            double total = qtd * preco;

            System.out.println("Total do produto: " + total);

            totalCompra += total;
        }

        System.out.println("Total da compra: " + totalCompra);
    }
}