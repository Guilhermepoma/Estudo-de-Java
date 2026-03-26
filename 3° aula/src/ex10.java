public class ex10 {
   public static void main(String[] args) {
        double salario = 2500.00;

        double bonus = (salario < 2000) ? salario * 0.15 : salario * 0.10;
        double salarioFinal = salario + bonus;

        System.out.println("Salário final com bônus: R$ " + salarioFinal);
   } 
}
