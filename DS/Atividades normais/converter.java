

import java.util.Scanner;

public class converter {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

    double fahrenheit, kelvin, c;

        System.out.println("Digite a quantidade de graus Celcius em que será convertido");
        c = ler.nextDouble();

        fahrenheit = (c * 9/5) + 32;

        kelvin = c + 273.15;

        System.out.println("A quantidade de graus celcius convertido em " + " Fahrenheit " + fahrenheit + " e " + " kelvin " + kelvin);


    }
}
