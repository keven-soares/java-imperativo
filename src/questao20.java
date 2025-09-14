import java.util.Scanner;

public class questao20 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite o valor da sua compra: ");
        double compra = leitor.nextDouble();
        if (compra <= 100){
            System.out.println("você nao tem direito a nenhum desconto");
        }else if (compra > 100 && compra <= 500){
            double desconto = compra * 0.1;
            double resultado = compra - desconto;
            System.out.printf("seu desconto foi de: R$ %.2f",desconto);
            System.out.printf("\nsua compra com o desconto foi de: R$ %.2f", resultado);
        }else if (compra > 500){
            double desconto = compra * 0.2;
            double resultado = compra - desconto;
            System.out.printf("seu desconto foi de: R$ %.2f",desconto);
            System.out.printf("\nsua compra com o desconto foi de: R$ %.2f", resultado);
        }
    }
}
