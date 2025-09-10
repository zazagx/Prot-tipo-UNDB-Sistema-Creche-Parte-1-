package UNDB.SistemaCreche.Pessoas;

public class Cuidador extends Funcionario{

    private String faixaEtaria;

    public Cuidador(String nome, int idade, String cargo,String faixaEtaria) {
        super(nome, idade, cargo);
        this.faixaEtaria = faixaEtaria;

    }
}
