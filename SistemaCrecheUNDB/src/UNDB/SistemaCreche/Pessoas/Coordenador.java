package UNDB.SistemaCreche.Pessoas;

public class Coordenador extends Funcionario{

    private String setorResponsavel;

    public Coordenador(String nome, int idade, String cargo,String setorResponsavel) {
        super(nome, idade, cargo);
        this.setorResponsavel = setorResponsavel;
    }
}
