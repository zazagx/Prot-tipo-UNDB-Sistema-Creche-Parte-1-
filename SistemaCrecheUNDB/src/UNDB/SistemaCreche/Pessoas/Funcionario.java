package UNDB.SistemaCreche.Pessoas;

public abstract class Funcionario extends Pessoa{
    private String cargo;

    public Funcionario(String nome, int idade,String cargo){
        setNome(nome);
        setIdade(idade);
        this.cargo = cargo;

    }
}
