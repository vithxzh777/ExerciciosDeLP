import java.util.Scanner;

public class atv3{
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int graus;

        System.out.println("Digite quantos graus se encontra agora");
        graus = ler.nextInt();

        if(graus > 25 ){
            System.out.println("Quente");
        }else if(graus < 0){
            System.out.println("Congelante");
        }else{  
            System.out.println("Agradável");
        }
}
}