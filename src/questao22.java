import java.util.Scanner;

public class questao22 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("primeiro ângulo: ");
        int a1 = leitor.nextInt();
        System.out.println("segundo ângulo: ");
        int a2 = leitor.nextInt();
        System.out.println("terceiro ângulo: ");
        int a3 = leitor.nextInt();

        if (a1 + a2 + a3 >= 180){
            if (a1 < 90 && a2 < 90 && a3 < 90){
                System.out.println("triângulo Acutângulo: todos os ângulos < 90°\n");
            }else if (a1 == 90 || a2 == 90 || a3 == 90){
                System.out.println("triângulo Retângulo: um ângulo = 90°\n");
            }else if (a1 > 90 || a2 > 90 || a3 > 90){
                System.out.println("triângulo Obtusângulo: um ângulo > 90°");
            }
        }else{
            System.out.println("não forma um triângulo");
        }
    }
}
