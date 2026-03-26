import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o preço do item: ");
        double preco = sc.nextDouble();
        
        if (preco > 100) {
            double desconto = preco * 0.1;
            double precoFinal = preco - desconto;
            System.out.println("Preço final: R$ " + precoFinal);
        } else {
            System.out.println("Preço final: " +  preco);
        }

    }
}
