import java.util.Scanner;

public class questao8 {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite um numero qualquer: ");
        int num1 = leitor.nextInt();
        System.out.println("digite mais dois numeros para ver se o primeiro esta contido no intervalo");
        System.out.println("início do intervalo: ");
        int numInicio = leitor.nextInt();
        System.out.println("final do intervalo: ");
        int numFinal = leitor.nextInt();
        if(num1 >= numInicio & num1 <= numFinal){
            System.out.println("dentro do intervalo");
        }else{
            System.out.println("fora do intervalo");
        }
    }
}
