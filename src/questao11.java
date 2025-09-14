public class questao11 {
    public static void main(String[] args) {
        double salario = 3.400;
        int anos = 3;
        if (anos > 5){
            double bonus = salario * 0.20;
            double novoSalario = salario + bonus;
            System.out.printf("seu bônus é de: R$ %.3f\n", bonus );
            System.out.printf("seu novo salário é de: R$ %.3f", novoSalario);
        } else if (anos >= 3 & anos <= 5){
            double bonus = salario * 0.15;
            double novoSalario = salario + bonus;
            System.out.printf("seu bônus é de: R$ %.3f", bonus);
            System.out.printf("seu novo salário é de: R$ %.3f", novoSalario);
        }else if (anos < 3 & anos > 0){
            double bonus = salario * 0.10;
            double novoSalario = salario + bonus;
            System.out.printf("seu bônus é de: R$ %.3f", bonus);
            System.out.printf("seu novo salário é de: R$ %.3f", novoSalario);
        }
    }
}
