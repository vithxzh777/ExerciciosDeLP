import java.util.Scanner;

public class atv5 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double media, nota1,nota2,nota3,nota4;

        System.out.println("Digite a primeira nota");
        nota1 = ler.nextDouble();

        System.out.println("Digite a segunda nota");
        nota2 = ler.nextDouble();

        System.out.println("Digite a terceira nota");
        nota3 = ler.nextDouble();

        System.out.println("Digite a quarta nota");
        nota4 = ler.nextDouble();

        media = (nota1 + nota2 + nota3 + nota4) /4;
        
        if(media > 7){
            System.out.println("Aprovado sua média foi de " + media);
        }else if(media >= 5){
            System.out.println("Recuperação média foi de " + media);
        }else{
            System.out.println("Reprovado média foi de " + media);
        }

}
}