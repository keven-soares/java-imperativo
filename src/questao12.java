import java.util.Scanner;

public class questao12 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite um numero inteiro qualquer pra ver se ele é primo: ");
        int numero = leitor.nextInt();

        if (numero < 2) {
            System.out.println("Não é primo");
            return;
        }

        for (int i = 2; i <= numero / 2; i++) {
            if (numero % i == 0) {
                System.out.println("Não é primo");
                return;
            }
        }

        System.out.println("É primo");
    }
}
