import java.util.Scanner;

///Senha correta

public class Exercicio10 {
    public static void main(String[] args) {

        int senha;
        Scanner scan = new Scanner(System.in);

        System.out.println("bem vindo! digite a senha: ");
        senha = scan.nextInt();

        if (senha == 2026) {
            System.out.println("acesso permitido");
        } else {
            System.out.println("acesso negado");
        }

    }

}
