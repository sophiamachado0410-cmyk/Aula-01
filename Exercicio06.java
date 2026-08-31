import java.util.Scanner;

///Conta dividida

public class Exercicio06 {
    public static void main(String[] args) {

       double total, vpessoas;
       int pessoas;
       Scanner scan = new Scanner(System.in);

       System.out.println("digite o valor total da conta: ");
       total = scan.nextDouble();

        System.out.println("digite quantas pessoas você quer dividir a conta: ");
        pessoas = scan.nextInt();

        vpessoas = total/pessoas;

        System.out.println("o total que cada um deverá pagar é de: " + vpessoas);


    }

}
