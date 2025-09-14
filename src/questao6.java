import java.util.Scanner;

public class questao6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite a sua idade: ");
        int idade = leitor.nextInt();
        if (idade > 0 & idade <= 12){
            System.out.println("criança");
        }if (idade > 12 & idade <= 17){
            System.out.println("adolescente");
        }if (idade > 17 & idade < 60) {
            System.out.println("adulto");
        }if (idade >= 60){
            System.out.println("idoso");
        }
    }
}
