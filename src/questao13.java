import java.util.Scanner;

public class questao13 {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("---sistema de calculo de frete---");
        System.out.println("digite o peso da encomenda: ");
        double peso = leitor.nextDouble();

        System.out.println("digite quantos km ela vai percorrer: ");
        double km = leitor.nextDouble();

        if (peso > 0 & peso <= 1){
            int valor = 10;
            double resultado = valor + (0.50 * km);
            System.out.printf("valor do frete: R$ %.2f", resultado);
        } else if (peso > 1 & peso < 5){
            int valor = 15;
            double resultado = valor + (0.80 * km);
            System.out.printf("valor do frete: R$ %.2f", resultado);
        } else if (peso >= 5){
            int valor = 20;
            double resultado = valor + (1 * km);
            System.out.printf("valor do frete: R$ %.2f", resultado);
        } else{
            System.out.println("valor inválido");
        }
    }
}
