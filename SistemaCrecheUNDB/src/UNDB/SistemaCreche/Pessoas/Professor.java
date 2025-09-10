package UNDB.SistemaCreche.Pessoas;

import UNDB.SistemaCreche.Turmas.Turma;

public class Professor extends Funcionario{

    Turma turma;
    private String turno;


    public Professor(String nome, int idade, String cargo, Turma turma, String turno) {
        super(nome, idade, cargo);
        this.turma = turma;
        this.turno = turno;

    }
}
