package UNDB.SistemaCreche.Turmas;
import UNDB.SistemaCreche.Pessoas.Aluno;
import UNDB.SistemaCreche.Pessoas.Professor;
import java.util.ArrayList;

public class Creche extends Turma {
    private static String faixaEtaria = "2-3 anos";
    private static int id = 1;
    private static String nome = "Creche";
    ArrayList<Aluno> listaAlunos = new ArrayList<>();



    public Creche(String turma, String turno) {
        super(turma, turno);


    }

    public static String getFaixaEtaria() {
        return faixaEtaria;
    }

    public static int getId() {
        return id;
    }

    public void adicionarAlunoATurma(Aluno aluno){
        listaAlunos.add(aluno);

    }
}
