/*6. Cadastro de Número Positivo - Peça ao usuário digitar um número inteiro.
•	Se for negativo, mostrar erro.
•	Se for zero, avisar que é neutro.
•	Se positivo, confirmar cadastro.
*/

import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        if (numero < 0) {
            System.out.println("Erro: número negativo");
        } else if (numero == 0) {
            System.out.println("O número é neutro (zero)");
        } else {
            System.out.println("Número cadastrado: " + numero);
        }
    }
}