package UNDB.SistemaCreche.Turmas;

import UNDB.SistemaCreche.Pessoas.Aluno;
import UNDB.SistemaCreche.Pessoas.Professor;

import java.util.ArrayList;

public abstract class Turma {
    //- Todas as turmas devem conter os atributos:
    // id, nome, faixa etária, turno, alunos e professor.

    private int id;
    private String nome;
    private String faixaEtaria;
    private String turno;
    private ArrayList<Aluno> alunos = new ArrayList<>();
    private ArrayList<Professor> professores = new ArrayList<>();

    public Turma(int id, String nome, String faixaEtaria, String turno, ArrayList<Aluno> alunos, ArrayList<Professor> professores) {
        this.id = id;
        this.nome = nome;
        this.faixaEtaria = faixaEtaria;
        this.turno = turno;
        this.alunos = alunos;
        this.professores = professores;
    }

    //FOI COM TEU PAI????? AAHAAAM

}
