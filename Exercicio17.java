import java.util.Scanner;

///Contagem regressiva

public class Exercicio17 {
    public static void main(String[] args) {

        int num;
        Scanner scan = new Scanner (System.in);

        System.out.println("escreva um número que vou fazer a contagem regressiva: ");
        num = scan.nextInt();

        while (num >= 0){
            System.out.println(num);
            num = num - 1;
        }

    }

}
