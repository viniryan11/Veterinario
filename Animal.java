package src;

import java.util.ArrayList;
import java.util.List;

public class Animal {
    private String nome;
    private String especie;
    private List<Atendimento> historico = new ArrayList<>();

    public Animal(String nome, String especie) {
        this.nome = nome;
        this.setEspecie(especie);
    }

    public String getNome() { return nome; }

    public List<Atendimento> getHistorico() {
        return historico;
    }

    public void adicionarAtendimento(Atendimento atendimento) {
        historico.add(atendimento);
    }

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}
}