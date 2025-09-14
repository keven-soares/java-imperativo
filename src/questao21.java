import java.util.Scanner;

public class questao21 {
    public static void main(String[] args) {
        System.out.println("=== VALIDADOR DE SENHA ===");
        System.out.println("Regras:");
        System.out.println("- Pelo menos 8 caracteres");
        System.out.println("- Pelo menos uma letra maiúscula");
        System.out.println("- Pelo menos um número");
        System.out.println("- Pelo menos um caractere especial (@, #, $, %)");
        System.out.println("==========================");

        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite a senha: ");
        String senha = leitor.nextLine();

        boolean tamanho = false;
        boolean maiuscula = false;
        boolean numero = false;
        boolean especial = false;

        if (senha.length() >= 8) {
            tamanho = true;
        }

        for (int i = 0; i < senha.length(); i++) {
            char c = senha.charAt(i);
            if (Character.isUpperCase(c)) {
                maiuscula = true;
                break;
            }
        }

        for (int i = 0; i < senha.length(); i++) {
            char c = senha.charAt(i);
            if (Character.isDigit(c)) {
                numero = true;
                break;
            }
        }

        for (int i = 0; i < senha.length(); i++) {
            char c = senha.charAt(i);
            if (c == '@' || c == '#' || c == '$' || c == '%') {
                especial = true;
                break;
            }
        }

        System.out.println("\n=== RESULTADO ===");

        if (tamanho && maiuscula && numero && especial) {
            System.out.println("Senha válida!");
        }else {
            System.out.println("Senha inválida.");
            if (!tamanho) {
                System.out.println("Deve ter pelo menos 8 caracteres");
            }
            if (!maiuscula) {
                System.out.println("Deve conter pelo menos uma letra maiúscula");
            }
            if (!numero) {
                System.out.println("Deve conter pelo menos um número");
            }
            if (!especial) {
                System.out.println("Deve conter pelo menos um caractere especial (@, #, $, %)");
            }
        }
    }
}