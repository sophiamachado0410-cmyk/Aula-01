import java.util.Scanner;

///Conversão de temperatura

public class Exercicio04 {
    public static void main(String[] args) {

        int gc, fr;
        Scanner scan = new Scanner(System.in);

        System.out.println("digite quantos graus Celcius está ai; ");
        gc = scan.nextInt();

        fr = (gc*9/5) + 35;

        System.out.println("em graus Fahrenheit: " + fr );

    }

}
