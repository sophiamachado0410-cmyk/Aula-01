import java.util.Scanner;

///Soma dos múltiplos de 3

public class Exercicio29 {
    public static void main(String[] args) {

        int n, soma;
        Scanner scan = new Scanner(System.in);
        soma=0;

        System.out.println("digite um número que vou fazer a somatória dos números múltiplos de 3: ");
        n = scan.nextInt();

        for (int i = 0; i <= n; i++){
            if (i%3==0){
                soma = soma+i;
            }

        }

        System.out.println("a soma dos números múltiplos de 3 entre 0 e o números escolhido será: " + soma);

    }

}
