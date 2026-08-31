import java.util.Scanner;

///Consumo médio de combustível

public class Exercicio05 {
    public static void main(String[] args) {

        int dist, consu, combus;
        Scanner scan = new Scanner (System.in);

        System.out.println("digite a distância percorrida: ");
        dist = scan.nextInt();

        System.out.println("digite o combustivél gasto: ");
        combus= scan.nextInt();

        consu= combus/dist;

        System.out.println("o consumo foi de: " + consu);

        scan.close();

    }

}
