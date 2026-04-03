package src;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ClinicaSis {
    private List<Dono> donos = new ArrayList<>();
    private List<Veterinario> veterinarios = new ArrayList<>();

    public void cadastrarDono(Dono dono) {
        donos.add(dono);
    }

    public Dono login(String email, String senha) {
        for (Dono d : donos) {
            if (d.getEmail().equals(email) && d.getSenha().equals(senha)) {
                return d;
            }
        }
        return null;
    }

    public void adicionarVeterinario(Veterinario v) {
        veterinarios.add(v);
    }

    public List<Veterinario> getVeterinarios() {
        return veterinarios;
    }

    // REGRA: 1 atendimento a cada 24h
    public boolean podeAgendar(Animal animal) {
        List<Atendimento> historico = animal.getHistorico();

        if (historico.isEmpty()) return true;

        Atendimento ultimo = historico.get(historico.size() - 1);

        Duration diferenca = Duration.between(
                ultimo.getData(),
                LocalDateTime.now()
        );

        return diferenca.toHours() >= 24;
    }

    public void agendarAtendimento(Animal animal, Veterinario vet) {
        if (podeAgendar(animal)) {
            Atendimento a = new Atendimento(animal, vet, LocalDateTime.now());
            animal.adicionarAtendimento(a);
            System.out.println("Atendimento agendado!");
        } else {
            System.out.println("Erro: já existe atendimento nas últimas 24h.");
        }
    }
}