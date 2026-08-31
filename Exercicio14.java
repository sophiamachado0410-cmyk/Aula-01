import java.util.Scanner;

///Faixa etária

public class Exercicio14 {
    public static void main(String[] args) {

        int idade;
        Scanner scan = new Scanner (System.in);

        System.out.println("digite sua idade: ");
        idade = scan.nextInt();

        if (idade <= 11) {
            System.out.println("você é uma criança");
        } else if (idade > 11 && idade <= 17) {
            System.out.println("você é um adolecente");
        } else if (idade>17 && idade<59) {
            System.out.println("você é um adulto");
        }else {
            System.out.println("você é um idoso");
        }

    }

}
