import java.util.Scanner;

public class questao9 {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("primeiro lado do triangulo: ");
        double lado1 = leitor.nextDouble();

        System.out.println("segundo lado: ");
        double lado2 = leitor.nextDouble();

        System.out.println("terceiro lado: ");
        double lado3 = leitor.nextDouble();


        if (lado1 + lado2 >= lado3 & lado1 + lado3 >= lado2 & lado2 + lado3 >= lado1){
            if(lado1 == lado2 & lado2 == lado3){
                System.out.println("Equilátero: todos os lados iguais");
            }else if(lado1 == lado2 || lado1 == lado3 || lado2 == lado3){
                System.out.println("Isósceles: dois lados iguais");
            }else{
                System.out.println("Escaleno: todos os lados diferentes");
            }
        }else{
            System.out.println("não forma um triangulo!!!");
        }
    }
}
