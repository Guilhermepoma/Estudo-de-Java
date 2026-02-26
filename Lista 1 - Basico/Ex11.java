
import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite sua função (ex: estudante, professor): ");
        String funcao = sc.nextLine();

        if (nome.isEmpty()) {
            System.out.println("Erro: nome não pode estar vazio");
        } else if (funcao.isEmpty()) {
            System.out.println("Erro: função não pode estar vazia");
        } else {
            System.out.println("Cadastro realizado!");
            System.out.println("Nome: " + nome);
            System.out.println("Função: " + funcao);
        }
    }
}