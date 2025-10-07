

import java.util.Scanner;

public class triangulo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double base, altura, area;

        System.out.println("Digite a base do triangulo");
        base = ler.nextDouble();

        System.out.println("Digite a altura do triangulo");
        altura = ler.nextDouble();

        area = (base * altura) / 2;

        System.out.println("a área do seu triangulo é " + area);
    }
}
