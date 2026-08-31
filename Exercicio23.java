import java.util.Scanner;

///Pesquisa da turma

public class Exercicio23 {
    public static void main(String[] args) {

        int idade, soma, media;
        Scanner scan = new Scanner (System.in);

        soma= 0;

        for (int i = 0; i <= 7; i++){
            System.out.println("digite a idade do aluno: ");
            idade = scan.nextInt();

            soma = soma+ idade;
        }

        media = soma/ 8;

        System.out.println("a soma de todas as idades foi de: " + soma);
        System.out.println(" a média das idades foi de: " + media);

    }

}
