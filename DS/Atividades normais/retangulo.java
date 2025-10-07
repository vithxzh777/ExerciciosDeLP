

import java.util.Scanner;

public class retangulo {
    public static void main(String[] args) {
       Scanner ler = new Scanner(System.in);

       float base, altura, area;

       System.out.println("Digite a base do retangulo");
       base = ler.nextFloat();

       System.out.println("Digite a altura do retangulo");
       altura = ler.nextFloat();

       area = (base * altura);

       System.out.println("A área do retângulo é " + area);
    }
}
