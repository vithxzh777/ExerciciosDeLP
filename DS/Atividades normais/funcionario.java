

import java.util.Scanner;

public class funcionario {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        float salario = 0,reajuste = 0, percentual, salarionovo;
        String funcionario;

        

        System.out.println("Digite o nome do funcionario");
        funcionario = ler.nextLine();

        System.out.println("Digite o seu salário");
        salario = ler.nextFloat();

        System.out.println("Digite o reajuste (0 a 100)");
        reajuste = ler.nextFloat();

        salarionovo = salario + (salario * reajuste)/100;

        System.out.println("O seu salario novo será " + salarionovo);
    }
}
