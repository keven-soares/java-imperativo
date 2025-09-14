import java.util.Scanner;

public class questao25 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite o valor da compra: ");
        double compra = leitor.nextDouble();
        System.out.println("sua compra foi no final de semana? digite S ou N: ");
        String dia = leitor.next();

        double bonus = compra / 10;

        if (compra > 9 && dia.equals("n")){
            System.out.println("seu bonus: " + bonus);
        }else if (compra > 9 && dia.equals("s")){
            System.out.println("seu bonus: " + bonus * 2);
        }
    }
}
