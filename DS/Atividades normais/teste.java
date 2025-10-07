import java.util.Scanner;

public class teste {
    public static void main(String[] args) {
        
       Scanner ler = new Scanner(System.in);


        double nota1,nota2,nota3,nota4,mediafinal;
        String nomeAluno;

        System.out.println("Digite o seu nome");
        nomeAluno = ler.nextLine();
           
        System.out.println("Digite a primeira nota");
        nota1 = ler.nextDouble();

        System.out.println("Digite a segunda nota");
        nota2 = ler.nextDouble();

        System.out.println("Digite a terceira nota");
        nota3 = ler.nextDouble();

        System.out.println("Digite a quarta nota");
        nota4 = ler.nextDouble();

        mediafinal = (nota1 + nota2 + nota3 + nota4) /4;

        if( mediafinal >= 5){
            System.out.println(" O aluno "  + nomeAluno + " PASSOU de bimestre com a média de " + mediafinal);
        }else{
            System.out.println(" O aluno "  + nomeAluno + " REPROVOU de bimestre com a média de " + mediafinal);
        }
    }
}
