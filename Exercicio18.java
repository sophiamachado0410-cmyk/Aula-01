import java.util.Scanner;

///Os 10 próximos números

public class Exercicio18 {
    public static void main(String[] args) {

        int num, contador;
        Scanner scan = new Scanner (System.in);

        contador = 0;

        System.out.println("digite um número que vou mostrar os próximos 10 números: ");
        num = scan.nextInt();

        for (int i = 0; i <= 9; i++) {
            contador = contador + 1;

            System.out.println(num+contador);
        }

    }

}
