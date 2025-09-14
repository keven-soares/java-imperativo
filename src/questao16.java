import java.util.Scanner;

public class questao16 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite o consumo de energia em kWh: ");
        double consumo = leitor.nextDouble();
        System.out.println("R - residencial ; C - comercial ; I - industrial");
        System.out.println("digite o tipo de intalação, (apenas a letra inicial): ");
        char instalacao = leitor.next().charAt(0);

        if (consumo <= 500 & instalacao == 'R' | instalacao == 'r') {
            double resultado = consumo * 0.70;
            System.out.printf("o valor da sua conta de energia foi de: R$ %.3f", resultado);
        } else if (consumo >= 500 & instalacao == 'R' | instalacao == 'r') {
            double resultado = consumo * 0.85;
            System.out.printf("o valor da sua conta de energia foi de: R$ %.3f", resultado);

        } else if (consumo <= 1000 & instalacao == 'C' | instalacao == 'c') {
            double resultado = consumo * 1;
            System.out.printf("o valor da sua conta de energia foi de: R$ %.3f", resultado);
        } else if (consumo > 1000 & instalacao == 'C' | instalacao == 'c') {
            double resultado = consumo * 1.2;
            System.out.printf("o valor da sua conta de energia foi de: R$ %.3f", resultado);

        } else if (consumo <= 5000 & instalacao == 'I' | instalacao == 'i'){
            double resultado = consumo * 1.5;
            System.out.printf("o valor da sua conta de energia foi de: R$ %.3f", resultado);
        } else if (consumo > 5000 & instalacao == 'I' | instalacao == 'i') {
            double resultado = consumo * 2;
            System.out.printf("o valor da sua conta de energia foi de: R$ %.3f", resultado);
        }

    }
}

