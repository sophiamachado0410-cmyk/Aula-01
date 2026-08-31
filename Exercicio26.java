import java.util.Scanner;

///Quantos alunos passaram

public class Exercicio26 {
    public static void main(String[] args) {

        int nota, maior;
        Scanner scan = new Scanner (System.in);

        maior= 0;

        for (int i = 0; i <= 9; i++){
            System.out.println("digite a nota: ");
            nota = scan.nextInt();

            if (nota>=6){
                maior= maior + 1;
            }

        }

        System.out.println("a quantidade de alunos que passaram foi de: " + maior);

    }

}


