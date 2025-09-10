package UNDB.SistemaCreche.Pessoas;
import java.util.Scanner;

public class Aluno extends Pessoa {

    private String necessidadeEspecial;
    private String qualNecessidade;
    public Responsavel responsavel;
    Scanner scanner = new Scanner(System.in);


    public String getQualNecessidade() {
        return qualNecessidade;
    }

    public void setQualNecessidade(String qualNecessidade) {
        this.qualNecessidade = qualNecessidade;
    }

    public Aluno(String nome, int idade, String necessidadeEspecial, Responsavel responsavel){
        setNome(nome);
        setIdade(idade);
        this.responsavel = responsavel;
        this.necessidadeEspecial = necessidadeEspecial;











    }

}
