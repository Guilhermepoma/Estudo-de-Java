// 14. Cadastro de Veículo
import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o modelo do veículo: ");
        String modelo = sc.nextLine();

        System.out.print("Digite a marca: ");
        String marca = sc.nextLine();

        System.out.print("Digite o preço: ");
        double preco = sc.nextDouble();

        if (modelo.isEmpty()) {
            System.out.println("Erro: modelo não pode estar vazio");
        } else if (marca.isEmpty()) {
            System.out.println("Erro: marca não pode estar vazia");
        } else if (preco <= 0) {
            System.out.println("Erro: preço deve ser maior que zero");
        } else {
            System.out.println("Veículo cadastrado!");
            System.out.println("Modelo: " + modelo);
            System.out.println("Marca: " + marca);
            System.out.println("Preço: R$ " + preco);
        }
    }
}