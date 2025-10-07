import java.util.Scanner;

public class atv1 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int num;

        System.out.println("Digite um número");
        num = ler.nextInt();

        if(num >= 0){
            System.out.println("O numero digitado é positivo");
        }else if (num == 0){
            System.out.println("O numero digitado é 0, mas é positivo");
        }else{
            System.out.println("O numero digitado é negativo");
        }
    }
}
