import java.util.Scanner;

public class questao10 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("em qual turno você estuda? digite M para (manhã), V para (tarde) ou N para (noite): ");
        char turno = leitor.next().charAt(0);
        if (turno == 'M' || turno == 'm'){
            System.out.println("bom dia!!");
        }else if (turno == 'V' || turno == 'v'){
            System.out.println("boa tarde!!");
        }else if (turno == 'N' || turno == 'n'){
            System.out.println("boa noite!!");
        }else{
            System.out.println("valor inválido");
        }

    }
}
