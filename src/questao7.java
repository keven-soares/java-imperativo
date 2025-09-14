import java.util.Scanner;

public class questao7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite o preço do produto: ");
        float preco = leitor.nextFloat();
        System.out.println("--------digite a forma de pagamento-----------");
        System.out.println("digite 1 para pagamento avista\ndigite 2 para pagamento a prazo: ");

        int formaPagamento = leitor.nextInt();

        switch (formaPagamento){
            case 1:
                double desconto = preco * 0.1;
                double resultado = preco - desconto;
                System.out.println("você obteve um desconto de " + desconto + " reais, valor da compra = " + resultado);
                break;
            case 2:
                double acrescimo = preco * 0.05;
                double resultado2 = preco + acrescimo;
                System.out.println("você obteve um acrescimo de " + acrescimo + " reais, valor da compra = " + resultado2);
                break;
        }
    }
}
