import java.util.Scanner;

///Caixa registradora simples

public class Exercicio25{
    public static void main(String[] args) {

        double preco, total;
        Scanner scan = new Scanner (System.in);

        System.out.println("digite o preço: ");
        preco = scan.nextDouble();
        total= preco;

        while (preco> 0){
            System.out.println("digite o próximo preço, quando não tiver mais compras, aperte 0");
            preco = scan.nextDouble();
            total= total+preco;

        }

        System.out.println("o total da compra foi de: " + total  );

    }

}
