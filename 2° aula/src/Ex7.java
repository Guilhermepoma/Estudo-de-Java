/*
7. Cadastro de Telefone com Tamanho Mínimo - Peça ao usuário digitar o telefone.
•	Não pode estar vazio.
•	Deve ter no mínimo 8 dígitos.
•	Mostrar erro se inválido.
 */

import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu telefone: ");
        String telefone = sc.nextLine();

        if (telefone.isEmpty()) {
            System.out.println("Telefone não pode estar vazio");
        } else if (telefone.length() < 8) {
            System.out.println("Telefone inválido - mínimo 8 dígitos");
        } else {
            System.out.println("Telefone cadastrado: " + telefone);
        }
    }
}