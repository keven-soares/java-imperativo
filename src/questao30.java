import java.util.Scanner;
public class questao30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Salário atual: R$ ");
        double salario = scanner.nextDouble();

        System.out.print("Cargo: ");
        String cargo = scanner.nextLine().toLowerCase();

        double percentual = 0;

        switch (cargo) {
            case "gerente":
                percentual = 0.15;
                break;
            case "supervisor":
                percentual = 0.12;
                break;
            case "analista":
                percentual = 0.08;
                break;
            case "assistente":
                percentual = 0.05;
                break;
            default:
                percentual = 0.03;
        }

        double aumento = salario * percentual;
        double novoSalario = salario + aumento;

        System.out.printf("Aumento: R$ %.2f%n", aumento);
        System.out.printf("Novo salário: R$ %.2f%n", novoSalario);
    }
}