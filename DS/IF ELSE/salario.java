import java.util.Scanner;

public class salario {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double ht,sb,sf,aum = 0;

        System.out.println("Digite o seu salario fixo");
        sb = ler.nextDouble();

        System.out.println("Digite a quantidade de horas trabalhadas");
        ht = ler.nextDouble();

        if(ht >= 35){
            aum = sb * 0.20;
            sb = sb + aum;
        }else{

        }

        System.out.println("Seu salario será de R$" + sb);
    }
}
