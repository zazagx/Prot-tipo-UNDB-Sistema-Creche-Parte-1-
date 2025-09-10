package UNDB.SistemaCreche.Principal;

import UNDB.SistemaCreche.Funcoes.Matricula;
import UNDB.SistemaCreche.Pessoas.*;
import UNDB.SistemaCreche.Turmas.Creche;
import UNDB.SistemaCreche.Turmas.Turma;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Aplicativo {

    void inicializar(Scanner scanner){
        System.out.println("\n"+"============== Sistema de Registro educacional ==============");
        System.out.println("Registrar:          Aluno        Funcionario");
        System.out.println("                      1                2");
        System.out.println("=============================================================");
        int resposta = scanner.nextInt();
        scanner.nextLine();

        if (resposta == 1){

            Aluno cadastroNovoAluno = cadastrarAluno(scanner);

        }
        if (resposta == 2){
            Funcionario cadastrarNovoFuncionario = cadastrarFuncionario(scanner);
        }
    }




    //public Turma cadastrarTurma(Scanner scanner){
     //   System.out.println("============> CADASTRO DE TURMA <================="+"\n");
    //    System.out.println("----------------------------TURMAS--------------------------------------------"+"\n"+
     //           "\n" +
      //          "                  Creche(2-3 anos)          Infantil(4-5 anos)         Cuidador(6 anos)"+"\n"
      //          + "Digite:              1                            2                       3"+"\n");
      //  System.out.println("-------------------------------------------------------------------------------");
       // int resposta = scanner.nextInt();
       // if (resposta == 1){
       //     System.out.println("=== Nova Creche ==="+"\n");

      //      System.out.println("Turma da creche(A-Z): ");
       //     String turma = scanner.nextLine();
       //     System.out.println("Turno: ");
        //    String turno = scanner.nextLine();

        //    return new Creche(turma,turno);

         //   System.out.println("Nova Turma Creche registrada com sucesso! "+"\n"+"Turma: "+turma);


            //Creche hehe


      //  }


    public Funcionario cadastrarFuncionario(Scanner scanner){
        System.out.println("===============> CADASTRO DE FUNCIONARIO <===================="+"\n");
        System.out.println("----------------------------Cargos----------------------------------"+"\n"+
                "\n" +
                "                  Professor          Coordenador         Cuidador"+"\n"
                + "Digite:              1                  2                  3"+"\n");
        System.out.println("--------------------------------------------------------------------");

        int resposta = scanner.nextInt();
        scanner.nextLine();
        if (resposta == 1){
            String cargo ="Professor";

            System.out.println("=== Cadastro de Professor ==="+"\n");
            System.out.println("Nome: ");
            String nome = scanner.nextLine();
            System.out.println("Idade: ");
            int idade = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Turno: ");
            String turno = scanner.nextLine();

            System.out.println("O professor "+ nome+" foi cadastrado com sucesso!");

            return new Professor(nome, idade,cargo,turno);

        }
        if (resposta == 2){
            String cargo = "Coordenador";
            System.out.println("=== Cadastro de Coordenador ==="+"\n");
            System.out.println("Nome: ");
            String nome = scanner.nextLine();
            System.out.println("Idade: ");
            int idade = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Setor responsável: ");
            String setorResponsavel = scanner.nextLine();

            System.out.println("O Coordenador "+ nome+" foi cadastrado com sucesso!");

            return new Coordenador(nome,idade,cargo,setorResponsavel);

        }
        if (resposta == 3){
            String cargo = "Cuidador";
            System.out.println("=== Cadastro de Cuidador ==="+"\n");
            System.out.println("Nome: ");
            String nome = scanner.nextLine();
            System.out.println("Idade: ");
            int idade = scanner.nextInt();
            scanner.nextLine();
            System.out.println("faixaEtaria: ");
            String faixaEtaria = scanner.nextLine();

            System.out.println("O Cuidador(a) "+ nome+" foi cadastrado com sucesso!");

            return new Cuidador(nome,idade,cargo,faixaEtaria);

        }
        return null;

    }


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

        Aluno cadastrarAluno (Scanner scanner){
        System.out.println("=== Cadastro de aluno ===");
        System.out.println("Nome: ");
        String nome = scanner.nextLine();
        System.out.println("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
           // System.out.println("----------------------------TURMAS--------------------------------------------"+"\n"+
           //         "\n" +
            //        "                  Creche(2-3 anos)          Infantil(4-5 anos)         Cuidador(6 anos)"+"\n"
             //       + "Digite:              1                            2                       3"+"\n");
            //int turma = scanner.nextInt();
            //if (turma == 1){


           // }
        System.out.println("Necessidade especial? (s/n): ");
        String necessidadeEspecial = scanner.nextLine();
        if (necessidadeEspecial.equalsIgnoreCase("s")){
            System.out.println("Qual a necessidade? ");
            String qualNecessidade = scanner.nextLine();
            necessidadeEspecial = qualNecessidade;

        }


        Responsavel responsavel = cadastrarResponsavel(scanner);

            System.out.println("Aluno "+ nome+" cadastrado com sucesso!"+"\n"+"Responsável: "+ responsavel.getNome());

        return new Aluno(nome,idade,necessidadeEspecial,responsavel);

    }


}
