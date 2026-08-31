import java.util.Scanner;

///Média de 4 temperaturas

public class Exercicio20 {
    public static void main(String[] args) {

        double temp, soma, media;
        Scanner scan = new Scanner (System.in);

        soma= 0;

        for (int i = 0; i <= 3; i ++) {
            System.out.println("digite a temperatura: ");
            temp = scan.nextDouble();
            soma= soma + temp;
        }

        media= soma/4;

        System.out.println("a média de temperatura que está ai é de: " + media);

    }

}
