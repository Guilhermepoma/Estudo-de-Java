import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        System.out.println("Escolha\n1-Cadastrar\n 2-Listar\n 3-Sair");
        Scanner sc = new Scanner(System.in);
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Cadastrar");
                break;
            case 2:
                System.out.println("Listar");
                break;
            case 3:
                System.out.println("Sair");
                break;
            default:
                System.out.println("Opção inválida");
        }
    }
}
