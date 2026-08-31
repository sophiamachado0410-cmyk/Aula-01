import java.util.Scanner;

///Repetição até digitar zero

public class Exercicio24 {
    public static void main(String[] args) {

        int num, soma;
        Scanner scan = new Scanner(System.in);

        System.out.println("digite um número: ");
        num = scan.nextInt();

        soma = num;

        while (num > 0) {
            System.out.println("digite números positivos que vou ir somando, quando digitar 0 eu paro: ");
            num = scan.nextInt();

            soma = soma + num;
        }

        System.out.println("a soma dos números foi de: " + soma);


    }
}