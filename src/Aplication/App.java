package Aplication;

import java.util.Scanner;

import entities.Quartos;

public class App {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Quartos[] aluguel = new Quartos[10];

		System.out.print("Quantos quartos deseja alugar?");
		int n = sc.nextInt();
		sc.nextLine();

		for (int i = 0; i < n; i++) {
			System.out.println();
			System.out.println("Aluguel #" + (i + 1));
			System.out.print("Nome: ");
			String nome = sc.nextLine();
			System.out.print("Email: ");
			String email = sc.nextLine();
			System.out.print("Quarto: ");
			int quarto = sc.nextInt();
			sc.nextLine();

			aluguel[quarto] = new Quartos(nome, email, quarto);
		}
		System.out.println();
		System.out.println("Quartos alugados: ");
		for (int i = 0; i < 10; i++) {
			if (aluguel[i] != null) {
				System.out.println(aluguel[i].getNumero() + ": " + aluguel[i].getNome() + ", " + aluguel[i].getEmail());
			}

		}

		sc.close();
	}
}
