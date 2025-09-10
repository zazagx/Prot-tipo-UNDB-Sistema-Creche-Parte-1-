package UNDB.SistemaCreche.Pessoas;

import java.util.ArrayList;

public class Responsavel extends Pessoa{

    private String telefone;
    private ArrayList<Aluno> parentesco = new ArrayList<>();

    public Responsavel(String nome, int idade, String telefone) {
        setNome(nome);
        setIdade(idade);
        this.telefone = telefone;
        //this.parentesco.add(parentesco);
    }
}
