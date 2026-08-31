import java.util.Scanner;

///Pode formar triângulo?

public class Exercicio12 {
    public static void main(String[] args) {

        int lado1, lado2, lado3;
        Scanner scan = new Scanner (System.in);

        System.out.println("digite o primeiro valor: ");
        lado1 = scan.nextInt();

        System.out.println("digite o segundo valor: ");
        lado2 = scan.nextInt();

        System.out.println("digite o terceiro valor: ");
        lado3 = scan.nextInt();

        if (lado1+lado2>lado3 && lado1+lado3>lado2 && lado2+lado3>lado1){
            System.out.println("é possivél fazer um triângulo");
        } else {
            System.out.println("não é possivél fazer um triângulo");
        }

    }

}