import java.util.Scanner;
public class questao28 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = leitor.nextInt();

        if (n % 3 == 0 && n % 5 == 0) {
            System.out.println("Múltiplo de 3 e 5");
        } else if (n % 3 == 0) {
            System.out.println("Múltiplo apenas de 3");
        } else if (n % 5 == 0) {
            System.out.println("Múltiplo apenas de 5");
        } else {
            System.out.println("Não é múltiplo de 3 nem de 5");
        }
    }
}
