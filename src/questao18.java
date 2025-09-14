import java.util.Scanner;

public class questao18 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite seu peso: ");
        double peso = leitor.nextDouble();
        System.out.println("digite a sua altura: ");
        double altura = leitor.nextDouble();

        double calculo = peso / (altura * altura);

        if (calculo < 18.5){
            System.out.println("abaixo do peso");
        }else if (calculo >= 18.5 && calculo <= 24.9){
            System.out.println("peso normal");
        }else if (calculo >= 25 && calculo <= 29.9){
            System.out.println("sobrepeso");
        }else if (calculo >= 30){
            System.out.println("obesidade");
        }
    }
}
