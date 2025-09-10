package UNDB.SistemaCreche.Funcoes;

import UNDB.SistemaCreche.Pessoas.Aluno;

public class Matricula {

    private int numeroMatricula;
    private String data;
    private String situacao;
    private String observacao;
    private String endereco;
    // - A matrícula deve possuir os atributos número de matrícula, data, situação, observações, endereço,
    // aluno, responsáveis, funcionário e turma.
    //- Devem ser criadas constantes relativas à situação da matrícula.


    public Matricula(int numeroMatricula, String data, String situacao, String endereco) {
        this.numeroMatricula = numeroMatricula;
        this.data = data;
        this.situacao = situacao;
        this.endereco = endereco;
    }

}
