// 13. Cadastro de Produto Mercado
import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do alimento: ");
        String nome = sc.nextLine();

        System.out.print("Digite a quantidade: ");
        int quantidade = sc.nextInt();

        if (nome.isEmpty()) {
            System.out.println("Erro: nome não pode estar vazio");
        } else if (quantidade <= 0) {
            System.out.println("Erro: quantidade deve ser maior que zero");
        } else {
            System.out.println("Produto cadastrado!");
            System.out.println("Alimento: " + nome);
            System.out.println("Quantidade: " + quantidade);
        }
    }
}