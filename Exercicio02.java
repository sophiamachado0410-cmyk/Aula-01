import java.util.Scanner;

///Perímetro de um retângulo

public class Exercicio02 {
    public static void main(String[] args) {

        int altura, base, peri;
        Scanner scan = new Scanner(System.in);

        System.out.println("digite a altura do retângulo: ");
        altura = scan.nextInt();
        System.out.println("digite a base do retângulo: ");
        base = scan.nextInt();

        peri = 2 * (altura+base);

        System.out.println("o perímetro do retângulo é: " + peri);

    }

}
