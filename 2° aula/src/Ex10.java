/*
10. Cadastro de Produto – Peça ao usuário digitar o Nome do produto e Preço
•	Nome não pode estar vazio
•	Preço deve ser maior que zero
(Se válido, mostrar dados cadastrados.)
*/
import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        String nome = sc.nextLine();

        System.out.print("Digite o preço: ");
        double preco = sc.nextDouble();

        if (nome.isEmpty()) {
            System.out.println("Erro: nome do produto não pode estar vazio");
        } else if (preco <= 0) {
            System.out.println("Erro: preço deve ser maior que zero");
        } else {
            System.out.println("Produto cadastrado!");
            System.out.println("Nome: " + nome);
            System.out.println("Preço: R$ " + preco);
        }
    }
}