/* 1. Cadastro de Email com Validação - Peça ao usuário para digitar um email.
•	Verifique se não está vazio.
•	Verifique se contém "@".
•	Se estiver inválido, mostrar mensagem de erro.
*/

import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu email: ");
        String email = sc.nextLine();

        if (email.isEmpty()) {
            System.out.println("O email esta vazio");
        } else if (email.contains("@")) {
            System.out.println("Email validado: " + email);
        } else {
            System.out.println("Email invalido");
        }
        
    }
}
