package src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ClinicaSis sistema = new ClinicaSis ();

        // Veterinários
        sistema.adicionarVeterinario(new Veterinario("Vinicin"));
        sistema.adicionarVeterinario(new Veterinario("Alan Sobrao"));

        try (Scanner sc = new Scanner(System.in)) {
			// Cadastro
			System.out.println("Cadastro");
			System.out.print("Nome: ");
			String nome = sc.nextLine();

			System.out.print("Email: ");
			String email = sc.nextLine();

			System.out.print("Senha: ");
			String senha = sc.nextLine();

			Dono dono = new Dono(nome, email, senha);
			sistema.cadastrarDono(dono);

			// Login
			System.out.println("\nLogin");
			System.out.print("Email: ");
			String lEmail = sc.nextLine();

			System.out.print("Senha: ");
			String lSenha = sc.nextLine();

			Dono logado = sistema.login(lEmail, lSenha);

			if (logado == null) {
			    System.out.println("Login inválido!");
			    return;
			}

			// Cadastro do animal
			System.out.print("Nome do animal: ");
			String nomeAnimal = sc.nextLine();

			System.out.print("Espécie: ");
			String especie = sc.nextLine();

			Animal animal = new Animal(nomeAnimal, especie);
			logado.adicionarAnimal(animal);

			// Agendamento
			System.out.println("\nVeterinários disponíveis:");
			for (Veterinario v : sistema.getVeterinarios()) {
			    System.out.println("- " + v.getNome());
			}

			System.out.print("Escolha o veterinário: ");
			String nomeVet = sc.nextLine();

			Veterinario escolhido = null;
			for (Veterinario v : sistema.getVeterinarios()) {
			    if (v.getNome().equals(nomeVet)) {
			        escolhido = v;
			    }
			}

			sistema.agendarAtendimento(animal, escolhido);

			// Histórico
			System.out.println("\nHistórico do animal:");
			for (Atendimento a : animal.getHistorico()) {
			    System.out.println(a);
			}
		}
    }
}
