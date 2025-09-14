public class questao15 {
    public static void main(String[] args) {
        int ano = 2020;
        if (ano % 4 == 0 & ano % 100 != 0 || ano % 400 == 0){
            System.out.println("ano bissexto");
        } else {
            System.out.println("ano não é bissexto");
        }
    }
}
