import java.util.Scanner;

///Desempenho no campeonato

public class Exercicio16 {
    public static void main(String[] args) {

        int vito, derro;
        Scanner scan = new Scanner (System.in);

        System.out.println("digite quantas vitórias seu time teve: ");
        vito= scan.nextInt();
        System.out.println("digite quantas derrotas seu time teve: ");
        derro = scan.nextInt();

        if (vito > derro) {
            System.out.println("teve um desempenho positivo");
        } else {
            System.out.println("seu time precisa ter um desempenho melhor");
        }
    }

}
