import java.util.Scanner;

public class maiormenor {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double n1, n2;

        System.out.println("Digite o primeiro número");
        n1 = ler.nextDouble();

        System.out.println("Digite o segundo número");
        n2 = ler.nextDouble();

        if(n1 == n2){
            System.out.println("Os dois números são iguais");
        }else if(n2 > n1){
            System.out.println("o segundo número digitado é maior");
        }else{
            System.out.println("O primeiro número digitado é maior");
        }
    }
}
