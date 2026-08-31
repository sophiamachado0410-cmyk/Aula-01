import java.util.Scanner;

///Contador de números pares

public class Exercicio30 {
    public static void main(String[] args) {

        int pares, num;
        Scanner scan = new Scanner (System.in);
        pares = 0;

        for (int i = 0; i <= 7; i++){
            System.out.println("digite um número: ");
            num = scan.nextInt();

            if (num%2==0){
                pares = pares + 1;
            }
        }

        System.out.println("a quantidade de pares que você digitou entre os 8 números foi de: " + pares);

    }

}
