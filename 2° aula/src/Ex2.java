/* 2. Cadastro de Idade -  Peça ao usuário para digitar a idade.
•	Se estiver vazia, mostrar erro.
•	Se idade for menor que 0 ou maior que 120, mostrar "Idade inválida".
•	Caso contrário, exibir idade cadastrada.
*/

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        String input = sc.nextLine();

        if (input.isEmpty()) {
            System.out.println("A idade esta vazia");
        } else {
            int idade = Integer.parseInt(input);

            if (idade < 0 || idade > 120) {
                System.out.println("Idade invalida");
            } else {
                System.out.println("Idade validada: " + idade);
            }
        }
    }
}
