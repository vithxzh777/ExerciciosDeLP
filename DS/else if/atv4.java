import java.util.Scanner;

public class atv4 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double valor;

        System.out.println("Digite o valor da compra");
        valor = ler.nextDouble();

        if(valor >= 200){
            System.out.println("há desconto de 20%");
            valor = valor -(valor * 0.20);
            System.out.println("O valor com desconto será de: R$"+valor);
        }else if(valor >= 100 && valor <= 199){
            System.out.println("há desconto de 10%");
            valor = valor -(valor * 0.10);
            System.out.println("O valor com desconto será de: R$"+valor);
        }else{
            System.out.println("Não há desconto.");
        }
}
}