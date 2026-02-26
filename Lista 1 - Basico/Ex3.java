/*3. Cadastro de Senha -  Peça ao usuário para digitar uma senha.
•	Não pode estar vazia.
•	Deve ter pelo menos 6 caracteres.
•	Mostrar mensagem de sucesso ou erro.
*/

import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite sua senha: ");
        String senha = sc.nextLine();

        if (senha.isEmpty()) {
            System.out.println("A senha esta vazia");
        } else if (senha.length() < 6) {
            System.out.println("A senha esta muito curta");
        } else {
            System.out.println("Senha validada: " + senha);
        }
    }
}
