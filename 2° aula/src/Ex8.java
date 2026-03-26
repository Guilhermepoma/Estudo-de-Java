/*
8. Cadastro de Usuário e Senha - Peça ao usuário digitar um nome e uma senha
•	Nenhum pode estar vazio
•	Senha deve ter no mínimo 6 caracteres
Mostrar mensagem de sucesso ou erro.
*/
import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite sua senha: ");
        String senha = sc.nextLine();

        if (nome.isEmpty()) {
            System.out.println("Erro: nome não pode estar vazio");
        } else if (senha.isEmpty()) {
            System.out.println("Erro: senha não pode estar vazia");
        } else if (senha.length() < 6) {
            System.out.println("Erro: senha deve ter no mínimo 6 caracteres");
        } else {
            System.out.println("Cadastro realizado com sucesso! Bem-vindo, " + nome);
        }
    }
}