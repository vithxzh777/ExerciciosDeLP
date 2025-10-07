

import java.util.Scanner;

public class imc {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double peso = 0, altura, imc;
        

        System.out.println("Diga o seu peso");
        peso = ler.nextDouble();

        System.out.println("Digite sua altura");
        altura = ler.nextDouble();

        imc = peso / (altura * altura);
        
        //%.2f%n serve para deixar em apenas duas casas decimais//
        System.out.printf("seu imc é  %.2f%n",imc);
    }
}
