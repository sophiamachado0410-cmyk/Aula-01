import java.util.Scanner;

///Área de um retângulo

public class Exercicio01 {
    public static void main(String[] args) {

      int altura, base, area;
      Scanner scan = new Scanner (System.in);

        System.out.println("digite o valor da altura do retângulo: ");
        altura = scan.nextInt();
        System.out.println("digite o valor da base do retângulo: ");
        base = scan.nextInt();

        area = base * altura;

        System.out.println("a área do retângulo será: " + area);

    }

}
