package src;

import java.util.ArrayList;
import java.util.List;

public class Dono {
    private String nome;
    private String email;
    private String senha;
    private List<Animal> animais = new ArrayList<>();

    public Dono(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public String getEmail() { return email; }
    public String getSenha() { return senha; }
    public String getNome() { return nome; }

    public void adicionarAnimal(Animal animal) {
        animais.add(animal);
    }

    public List<Animal> getAnimais() {
        return animais;
    }
}