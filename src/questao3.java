import java.util.Scanner;

public class questao3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite um número inteiro: ");
        int numero = leitor.nextInt();
        if(numero < 0){
            System.out.println("numero negativo");
        }else{
            System.out.println("numero positivo");
        }

    }
}
