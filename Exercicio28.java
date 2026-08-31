import java.util.Scanner;

///Menor número da sequência

public class Exercicio28 {
    public static void main(String[] args) {

        int num, menor;
        Scanner scan = new Scanner (System.in);


        System.out.println("digite um número: ");
        num = scan.nextInt();
        menor = num;

        for (int i = 0; i <= 3; i++){
            System.out.println("digite um número: ");
            num = scan.nextInt();

            if (num < menor){
                menor= num;
            }

        }

        System.out.println("o menor número da sequência é: " + menor);

    }

}
