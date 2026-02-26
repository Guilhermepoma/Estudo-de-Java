// 12. Cadastro de Livro
import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o título do livro: ");
        String titulo = sc.nextLine();

        System.out.print("Digite o preço: ");
        double preco = sc.nextDouble();

        if (titulo.isEmpty()) {
            System.out.println("Erro: título não pode estar vazio");
        } else if (preco <= 0) {
            System.out.println("Erro: preço deve ser maior que zero");
        } else {
            System.out.println("Livro cadastrado!");
            System.out.println("Título: " + titulo);
            System.out.println("Preço: R$ " + preco);
        }
    }
}