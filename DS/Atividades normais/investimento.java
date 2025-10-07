
import java.util.Scanner;

public class investimento {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double lucrobase,lucrofinal,imposto;

        System.out.println("Digite o lucro bruto ");
        lucrobase = ler.nextDouble();

        imposto = lucrobase *0.15;

        lucrofinal = lucrobase - imposto;

        System.out.println("O seu lucro final será de  " + lucrofinal);
        System.out.println("O valor de imposto será de   " + imposto);
    }
}
