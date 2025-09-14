import java.util.Scanner;
public class questao2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("=== CALCULADORA DE MÉDIA ===");
        System.out.println("Digite as 4 notas do bimestre");

        System.out.print("Nota do 1º bimestre: ");
        float nota1 = leitor.nextFloat();

        System.out.print("Nota do 2º bimestre: ");
        float nota2 = leitor.nextFloat();

        System.out.print("Nota do 3º bimestre: ");
        float nota3 = leitor.nextFloat();

        System.out.print("Nota do 4º bimestre: ");
        float nota4 = leitor.nextFloat();

        float media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println("\n=== RESULTADO ===");
        System.out.printf("Média: %.2f", media);

        if (media >= 7) {
            System.out.println("\nSituação: Aprovado");

        }if (media >= 5 & media < 7) {
            System.out.println("\nrecuperação");

        }else {
            System.out.println("\nSituação: Reprovado");
        }
    }
}
