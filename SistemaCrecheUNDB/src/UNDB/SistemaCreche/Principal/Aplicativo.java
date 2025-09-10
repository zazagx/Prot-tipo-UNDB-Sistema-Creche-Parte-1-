package UNDB.SistemaCreche.Principal;

import UNDB.SistemaCreche.Funcoes.Matricula;
import UNDB.SistemaCreche.Pessoas.Aluno;
import UNDB.SistemaCreche.Pessoas.Responsavel;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Aplicativo {
    public static Responsavel cadastrarResponsavel(Scanner scanner){
        System.out.println("=== Cadastro de Responsável ==="+"\n");
        System.out.println("Nome: ");
        String nome = scanner.nextLine();
        System.out.println("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Número de telefone: ");
        String telefone = scanner.nextLine();



        return new Responsavel(nome, idade, telefone);

    }

    public static Aluno cadastrarAluno (Scanner scanner){
        System.out.println("=== Cadastro de aluno ===");
        System.out.println("Nome: ");
        String nome = scanner.nextLine();
        System.out.println("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Necessidade especial? (s/n): ");
        String necessidadeEspecial = scanner.nextLine();
        if (necessidadeEspecial.equalsIgnoreCase("s")){
            System.out.println("Qual a necessidade? ");
            String qualNecessidade = scanner.nextLine();
            necessidadeEspecial = qualNecessidade;

        }


        Responsavel responsavel = cadastrarResponsavel(scanner);


        return new Aluno(nome,idade,necessidadeEspecial,responsavel);



    }
}
