import java.util.Scanner;

///Mochila pesada

public class Exercicio11 {
    public static void main(String[] args) {

        int peso;
        Scanner scan = new Scanner(System.in);

        System.out.println("digite o peso de sua mochila: ");
        peso = scan.nextInt();

        if (peso > 5){
            System.out.println("mochila pesada");
        } else {
            System.out.println("peso adequado");
        }

    }

}
