

import java.util.Scanner;

public class colaborador {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double horas,valorhora,bonus,salario,hm,semana = 4,salariofinal;

        System.out.println("Digite a quantidade de horas trabalhadas ");
        horas = ler.nextDouble();

        System.out.println("Digite o valor da hora");
        valorhora = ler.nextDouble();

        System.out.println("Digite o valor do bônus(caso n houver digite 0)");
        bonus = ler.nextDouble();

        hm = (horas * semana);

        salario = (valorhora * hm);

        bonus = (salario * (bonus /100));

        salariofinal = bonus + salario;

        System.out.println("O seu salário é de : " + salariofinal);
        System.out.println("Você trabalhou " +  hm  + " Horas em " + semana + " semanas");
        System.out.println("Seu bônus será de : " + bonus);
    }
}
