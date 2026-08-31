import java.util.Scanner;

///Somar apenas os positivos

public class Exercicio22 {
    public static void main(String[] args) {

        int num, soma;
        Scanner scan = new Scanner (System.in);

        soma = 0;

        for (int i = 0; i <= 5; i++ ){
            System.out.println("digite o número: ");
            num = scan.nextInt();

            if (num > 0){
                soma= soma+num;
            }
        }

        System.out.println("a soma de todos os positivos foi de: " + soma);


    }

}
