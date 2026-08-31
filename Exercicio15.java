import java.util.Scanner;

///Compra com frete

public class Exercicio15 {
    public static void main(String[] args) {

        int valorc;
        Scanner scan = new Scanner (System.in);

        System.out.println("digite o valor da compra: ");
        valorc = scan.nextInt();

        if (valorc >= 150){
            System.out.println("cliente recebeu frete grátis");
        } else {
            System.out.println("cliente paga o frete");
        }

    }

}
