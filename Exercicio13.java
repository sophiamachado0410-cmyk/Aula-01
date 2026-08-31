import java.util.Scanner;

///Tipo de triângulo

public class Exercicio13 {
    public static void main(String[] args) {

      int a, b, c;
      Scanner scan = new Scanner (System.in);

        System.out.println("digite o valor do primeiro lado: ");
        a = scan.nextInt();
        System.out.println("digite o valor do segundo lado: ");
        b = scan.nextInt();
        System.out.println("diugite o valor do terceiro lado: ");
        c = scan.nextInt();

        if (a == b && b == c) {
            System.out.println("o triângulo é equilátero");
        } else if (a == b || a == c || b == c) {
            System.out.println("o triângulo é isósceles");
        } else {
            System.out.println("o triângulo é escaleno");
        }

    }

}