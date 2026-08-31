import java.util.Scanner;

///Volume de uma caixa

public class Exercicio08 {
    public static void main(String[] args) {

        int comprimento, largura, altura, volume;
        Scanner scan = new Scanner(System.in);

        System.out.println("digite a medida do comprimento: ");
        comprimento = scan.nextInt();

        System.out.println("digite a medida da largura: ");
        largura = scan.nextInt();

        System.out.println("digite a medida da altura: ");
        altura = scan.nextInt();

        volume = comprimento*largura*altura;

        System.out.println("o volume da caixa é: " + volume);

    }

}
