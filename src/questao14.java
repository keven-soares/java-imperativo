import java.util.Scanner;

public class questao14 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("atleta, digite sua idade: ");
        int idade = leitor.nextInt();


        if (idade >= 5 & idade <= 12){
            System.out.println("atleta infantil");
        } else if (idade > 12 & idade <= 17){
            System.out.println("atleta juvenil");
        } else if (idade >= 18 & idade <= 40){
            System.out.println("atleta adulto");
        } else if (idade > 40){
            System.out.println("atleta master");
        } else {
            System.out.println("idade inválida, só é considerado atleta a partir dos 5 anos");
        }
    }
}
