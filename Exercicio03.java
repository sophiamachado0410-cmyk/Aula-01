import java.util.Scanner;

///Valor do troco

public class Exercicio03 {
    public static void main(String[] args) {

        double vpago, vcompra, troco;
        Scanner scan = new Scanner (System.in);

        System.out.println("digite o valor da compra: ");
        vcompra = scan.nextDouble();

        System.out.println("digite o valor que você utilizou pra pagar: ");
        vpago = scan.nextDouble();

        troco = vpago - vcompra;

        System.out.println("você deve receber de troco: " + troco);

    }

}
