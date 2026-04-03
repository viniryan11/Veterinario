package src;

import java.time.LocalDateTime;

public class Atendimento {
    private Animal animal;
    private Veterinario veterinario;
    private LocalDateTime data;

    public Atendimento(Animal animal, Veterinario veterinario, LocalDateTime data) {
        this.animal = animal;
        this.veterinario = veterinario;
        this.data = data;
    }

    public LocalDateTime getData() {
        return data;
    }

    public String toString() {
        return "Animal: " + animal.getNome() +
               " | Vet: " + veterinario.getNome() +
               " | Data: " + data;
    }
}
