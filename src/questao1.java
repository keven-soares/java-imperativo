import java.util.Scanner;

public class questao1 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("quantos anos você tem? ");
        int idade = leitor.nextInt();
        if (idade >= 18 & idade <= 115) {
            System.out.println("maior de idade");
        } else if (idade >= 1 & idade <= 17){
            System.out.println("menor de idade");
        }
    }
}
