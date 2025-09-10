package UNDB.SistemaCreche.Principal;
import UNDB.SistemaCreche.Pessoas.Aluno;
import UNDB.SistemaCreche.Pessoas.Funcionario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Aplicativo app = new Aplicativo();

        //app.cadastrarFuncionario(scanner);
        app.inicializar(scanner);










        //Aluno novoaluno = cadastrarAluno(scanner);
        //System.out.println("Aluno "+ novoaluno.getNome()+" cadastrado com sucesso!"+"\n"+"Responsável: "+ novoaluno.responsavel.getNome());


    }
}
