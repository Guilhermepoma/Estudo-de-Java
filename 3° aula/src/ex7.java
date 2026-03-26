import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua idade: ");
        int idade = sc.nextInt();

        if (idade > 60) {
            System.out.println("Voce é idoso");
        } else if (idade >= 18 && idade <= 59){
            System.out.println("Voce é adulto");
        } else if (idade >= 13 && idade <= 17){
            System.out.println("Voce é adolecente");
        } else if (idade >= 0 && idade <= 12){
            System.out.println("Voce é criança");
        } else {
            System.out.println("Erro");
        }

    }
}
