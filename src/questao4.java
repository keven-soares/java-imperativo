import java.util.Scanner;

public class questao4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite o primeiro numero: ");
        int num1 = leitor.nextInt();

        System.out.println("digite o segundo numero: ");
        int num2 = leitor.nextInt();

        System.out.println("agora digite a operação desejada: (+,-,x,:)");
        char operacao = leitor.next().charAt(0);

        int resultado = 0;

        switch (operacao) {
            case '+':
                resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
                break;

            case '-':
                resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
                break;

            case 'X':
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
                break;

            case ':':
                if (num2 == 0) {
                    System.out.println("Erro: divisão por zero");
                } else {
                    double resultado1 = (double) num1 / num2;
                    System.out.println("Resultado: " + resultado1);
                }
                break;
        }
    }
}