import java.util.Scanner;

///Múltiplo de 5

public class Exercicio09 {
    public static void main(String[] args) {

        int num;
        Scanner scan = new Scanner(System.in);


        System.out.println("digite um número que vou informar se é um múltiplo de 5: ");
        num = scan.nextInt();

        if (num % 5 == 0) {
            System.out.println("seu número é um múltiplo de 5");
        } else {
            System.out.println("seu número não é um múltiplo de 5");
        }


    }

}
