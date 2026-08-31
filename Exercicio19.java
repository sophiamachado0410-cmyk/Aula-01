import java.util.Scanner;

///Soma de 5 valores

public class Exercicio19 {
    public static void main(String[] args) {

        int num, soma;
        Scanner scan = new Scanner (System.in);
        soma = 0;

        for ( int i= 0; i<= 4; i++){
            System.out.println("digite o número: ");
            num = scan.nextInt();

            soma = soma + num;
        }

        System.out.println("a soma final dos números foi: " + soma);

    }

}
