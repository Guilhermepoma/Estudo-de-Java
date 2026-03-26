/* 4. Cadastro de Nome Completo -  Peça ao usuário para digitar nome completo.
•	Não pode estar vazio.
•	Deve conter pelo menos um espaço (nome e sobrenome).
•	Caso contrário, pedir para digitar nome completo.
*/

import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();

        if (nome.isEmpty()) {
            System.out.println("O nome esta vazio");
        } else if (!nome.contains(" ")) {
            System.out.println("Nome invalido - digite nome e sobrenome");
        } else {
            System.out.println("Nome validado: " + nome);
        }
    }
}
