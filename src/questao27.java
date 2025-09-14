import java.util.Scanner;

public class questao27 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite o valor a pagar: ");
        double valor = leitor.nextDouble();
        System.out.println("o que você achou do serviço? digite uma nota de 1 a 5: ");
        int nota = leitor.nextInt();

        if (nota == 1) {
            System.out.println("valor a pagar: R$ " + valor);
        } else if (nota == 2) {
            double desconto = valor * 0.05;
            double resultado = valor + desconto;
            System.out.println("valor a pagar: R$ " + resultado);

        } else if (nota == 3) {
            double desconto = valor * 0.10;
            double resultado = valor + desconto;
            System.out.println("valor a pagar: R$ " + resultado);

        } else if (nota == 4) {
            double desconto = valor * 0.15;
            double resultado = valor + desconto;
            System.out.println("valor a pagar: R$ " + resultado);

        } else if (nota == 5) {
            double desconto = valor * 0.20;
            double resultado = valor + desconto;
            System.out.println("valor a pagar: R$ " + resultado);
        }
    }
}