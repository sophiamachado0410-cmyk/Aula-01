import java.util.Scanner;

///Idade em dias

public class Exercicio07 {
    public static void main(String[] args) {

       int idade, dias;
       Scanner scan = new Scanner (System.in);

        System.out.println("digite sua idade que vou mostrar em dias: ");
        idade = scan.nextInt();

        dias = idade * 365;

        System.out.println("sua idade em dias será: " + dias);

    }

}
