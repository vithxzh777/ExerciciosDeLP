

import java.util.Scanner;

public class vendedores {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        float salario, salariofinal, vendas;

        System.out.println("Digite quando é seu salario");
        salario = ler.nextFloat();

        System.out.println("Digite quantas vendas você fez");
        vendas = ler.nextFloat();

        salariofinal = (vendas + salario) * 5/100 + salario;
        
        System.out.println("Seu salario final sera de R$"+salariofinal);
    }
}
