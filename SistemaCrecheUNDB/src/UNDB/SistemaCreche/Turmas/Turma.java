package UNDB.SistemaCreche.Turmas;
import UNDB.SistemaCreche.Pessoas.Aluno;
import UNDB.SistemaCreche.Pessoas.Professor;
import java.util.ArrayList;

public abstract class Turma {
    //- Todas as turmas devem conter os atributos:
    // id, nome, faixa etária, turno, alunos e professor.

    private String turma;
    //private String nome;
    //private String faixaEtaria;
    private String turno;
    //private ArrayList<Aluno> alunos = new ArrayList<>();
    //private ArrayList<Professor> professores = new ArrayList<>();

    public Turma(String turma, String turno) {
        this.turma = turma;
        //this.nome = nome;
        //this.faixaEtaria = faixaEtaria;
        this.turno = turno;
        //this.alunos = alunos;
        //this.professores = professores;
    }



}
