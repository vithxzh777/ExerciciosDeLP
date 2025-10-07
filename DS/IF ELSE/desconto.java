import java.util.Scanner;

public class desconto {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double produtos, entrada, descont = 0;

        System.out.println("Digites quantos items foram comprados");
        produtos = ler.nextDouble();

        System.out.println("Digite o valor da conta");
        entrada = ler.nextDouble();

        if(produtos >= 20){
            descont = (entrada * 0.15);
            entrada = entrada - descont ;
        }else{
            descont = entrada * 0.05;
            entrada = entrada - descont ;
        }
        System.out.println("O valor final com o desconto será de: R$ " + entrada );
    }
}