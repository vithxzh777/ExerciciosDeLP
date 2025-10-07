

import java.util.Scanner;

public class aluno {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        
        float nota1, nota2, nota3, nota4, media;
        String nomeAluno;

        System.out.println("Digite o nome do aluno");
        nomeAluno = ler.nextLine();

        System.out.println("Digite a primeira nota");
        nota1 = ler.nextFloat();

        System.out.println("Digite a segunda nota");
        nota2 = ler.nextFloat();

        System.out.println("Digite a terceira nota");
        nota3 = ler.nextFloat();

        System.out.println("Digite a quarta nota");
        nota4 = ler.nextFloat();

        media =(nota1 + nota2 + nota3 + nota4)/4;

        System.out.println("a média do aluno é " + media);

    }
}
