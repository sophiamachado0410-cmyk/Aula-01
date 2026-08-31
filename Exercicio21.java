import java.util.Scanner;

///Contador de notas altas

public class Exercicio21 {
    public static void main(String[] args) {

        int nota, maior;
        Scanner scan = new Scanner (System.in);
        maior= 0;

        for (int i = 0; i <=5; i++){
            System.out.println("digite a nota: ");
            nota = scan.nextInt();

            if (nota>= 8){
                maior= maior + 1;
            }

            System.out.println("os números que são maiores ou iguais a 8 é: " + maior);
        }

    }

}
