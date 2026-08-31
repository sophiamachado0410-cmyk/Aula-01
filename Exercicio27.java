import java.util.Scanner;

///Maior número da sequência

public class Exercicio27 {
    public static void main(String[] args) {

        int num, maior;
        Scanner scan = new Scanner (System.in);

        System.out.println("digite o número: ");
        num= scan.nextInt();
        maior = num;

        for (int i = 0; i <=3; i++){
            System.out.println("digite o número: ");
            num = scan.nextInt();

            if (num>maior){
                maior= num;
            }
        }

        System.out.println("o maior número da sequência foi: " + maior);

    }

}
