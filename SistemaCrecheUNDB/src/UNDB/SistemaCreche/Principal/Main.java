package UNDB.SistemaCreche.Principal;

import UNDB.SistemaCreche.Pessoas.Aluno;

import java.util.Scanner;

import static UNDB.SistemaCreche.Principal.Aplicativo.cadastrarAluno;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Aluno novoaluno = cadastrarAluno(scanner);
        System.out.println("Aluno "+ novoaluno.getNome()+" cadastrado com sucesso!"+"\n"+"Responsável: "+ novoaluno.responsavel.getNome());


    }
}
