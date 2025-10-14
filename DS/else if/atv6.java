import java.util.Scanner;

public class atv6 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        
        double nota;

        System.out.println("Digite a sua nota de 0 a 10");
        nota = ler.nextDouble();

        if(nota == 9 || nota == 10){
            System.out.println("Excelente");
        }else if(nota >= 7){
            System.out.println("Bom");
        }else if(nota >4){
            System.out.println("Regular");
        }else if(nota >= 0){
            System.out.println("Insuficiente");
        }else{
            System.out.println("Não se pode digitar números negativos");
        }

    }
}
