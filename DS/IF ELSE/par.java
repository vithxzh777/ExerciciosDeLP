import java.util.Scanner;

public class par {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int n;

        System.out.println("Digite um número para ver se ele é impar ou par");
        n = ler.nextInt();

        if(n % 2 == 0){
            System.out.println("Seu número é par");
        }else{
            System.out.println("Seu número é impar");
        }
    }
}
