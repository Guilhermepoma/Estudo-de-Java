/*5. Cadastro de CPF (Validação Simples) -  Peça ao usuário digitar o CPF.
•	Não pode estar vazio.
•	Deve ter 11 caracteres.
•	Se diferente disso, mostrar erro.
(Sem validar cálculo do CPF, apenas tamanho)
*/
import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu CPF: ");
        String cpf = sc.nextLine();

        if (cpf.isEmpty()) {
            System.out.println("CPF não pode estar vazio");
        } else if (cpf.length() != 11) {
            System.out.println("CPF inválido - deve ter 11 caracteres");
        } else {
            System.out.println("CPF cadastrado: " + cpf);
        }
    }
}