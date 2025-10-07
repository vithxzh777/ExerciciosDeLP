import java.util.Scanner;

public class atv2 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int idade;

        System.out.println("Digite a sua idade");
        idade = ler.nextInt();

        if(idade > 16){
            System.out.println("Você pode votar");
        }else if(idade == 16){
            System.out.println("Você tem 16 anos mas pode votar");
        }else if(idade < 0){
            System.out.println("Você não pode informar uma idade negativa");
        }else{
            System.out.println("Você não pode votar");
        }
    }
}
