package Aplication;

import java.util.Scanner;

public class App {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Quantos quartos deseja alugar?");
		int n = sc.nextInt();
		sc.nextLine();
		String[] list_nomes = new String[10];
		String[] list_emails = new String[10];
		int[] list_quartos = new int[10];

		for (int i = 0; i < n; i++) {
			System.out.println("");
			System.out.println("Aluguel #" + (i + 1));
			System.out.print("Nome: ");
			String nome = sc.nextLine();
			System.out.print("Email: ");
			String email = sc.nextLine();
			System.out.print("Quarto: ");
			int quarto = sc.nextInt();
			sc.nextLine();

			list_nomes[quarto] = nome;
			list_emails[quarto] = email;
			list_quartos[quarto] = quarto;

		}
		System.out.println("");
		System.out.println("Quartos alugados: ");
		for (int i = 0; i < 10; i++) {
			if (list_nomes[i] != null) {
				System.out.println(list_quartos[i] 
						+ ": " 
						+ list_nomes[i] 
						+ ", " 
						+ list_emails[i]

				);

			}

		}

		sc.close();
	}
}
