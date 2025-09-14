public class questao17 {
    public static void main(String[] args) {
        int n1 = 12;
        int n2 = 45;
        int n3 = 23;

        int menor, medio, maior;

        if (n1 <= n2 && n1 <= n3){
            menor = n1;
            if (n2 <= n3){
                medio = n2;
                maior = n3;
            }else{
                medio = n3;
                maior = n2;
            }
        }else if (n2 <= n1 && n2 <= n3){
            menor = n2;
            if (n1 <= n3){
                medio = n1;
                maior = n3;
            }else{
                medio = n3;
                maior = n1;
            }
        }else{
            menor = n3;
            if (n1 <= n2){
                medio = n1;
                maior = n2;
            }else{
                medio = n2;
                maior = n1;
            }
        }
        System.out.printf("ordem crescente: "+ menor + "," + medio + "," + maior);
    }
}
