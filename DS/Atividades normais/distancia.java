

import java.util.Scanner;

public class distancia {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double dtotal,cg,media;

        System.out.println("Digite quantos KM você andou no total");
        dtotal = ler.nextDouble();

        System.out.println("Digite a quantidade de combustível gasto");
        cg = ler.nextDouble();

        media = dtotal / cg;

        System.out.println("A média de combustível gasto será de : " + media + " litros por KM");
        
        if( media >= 40){
            System.out.println("Você tem um consumo alto");
        }else{
            System.out.println("Você tem um consumo moderado");
        }

    }
}
