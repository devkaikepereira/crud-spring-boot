package com.br.crud;

import com.br.crud.entities.User;
import com.br.crud.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class CrudApplication implements CommandLineRunner {

	@Autowired
	private UserService userService;

	public static void main(String[] args) {
		SpringApplication.run(CrudApplication.class, args);
	}

	@Override
	public void run(String... args) {

		Scanner sc = new Scanner(System.in);
		int n;

		do {

			System.out.println("\n- - - - CRUD DE USUÁRIOS - - - -");
			System.out.println("1. Adicionar usuário");
			System.out.println("2. Listar usuários");
			System.out.println("3. Atualizar usuário");
			System.out.println("4. Deletar usuário");
			System.out.println("5. Sair");
			System.out.print(">> ");

			n = sc.nextInt();
			sc.nextLine(); // limpa buffer

			switch (n) {

				case 1:

					System.out.print("Nome: ");
					String name = sc.nextLine();

					System.out.print("E-mail: ");
					String email = sc.nextLine();

					System.out.print("Senha: ");
					String password = sc.nextLine();

					User user = new User(null, name, email, password);

					userService.insert(user);

					System.out.println("Usuário cadastrado com sucesso!");
					break;

				case 2:

					System.out.println("\n--- LISTA DE USUÁRIOS ---");

					userService.findAll().forEach(u ->
							System.out.println(
									"ID: " + u.getId() +
											" | Nome: " + u.getName() +
											" | Email: " + u.getEmail()
							)
					);

					break;

				case 3:
					System.out.print("Digite o ID do usuário que deseja atualizar: ");
					Long updateId = sc.nextLong();
					sc.nextLine();

					User existingUser = userService.findById(updateId);

					if (existingUser == null) {
						System.out.println("Usuário não encontrado!");
						break;
					}

					System.out.print("Novo nome: ");
					String newName = sc.nextLine();

					System.out.print("Novo e-mail: ");
					String newEmail = sc.nextLine();

					System.out.print("Nova senha: ");
					String newPassword = sc.nextLine();

					User updatedUser = new User(null, newName, newEmail, newPassword);

					userService.update(updateId, updatedUser);

					System.out.println("Usuário atualizado com sucesso!");
					break;

				case 4:
					System.out.print("Digite o ID do usuário: ");
					Long deleteId = sc.nextLong();
					sc.nextLine();

					User userToDelete = userService.findById(deleteId);

					if (userToDelete == null) {
						System.out.println("Usuário não encontrado!");
						break;
					}

					userService.delete(deleteId);

					System.out.println("Usuário removido com sucesso!");
					break;

				case 5:
					System.out.println("Aplicação encerrada!");
					break;

				default:
					System.out.println("ERROR: parâmetro inválido!");
			}

		} while (n != 5);

		sc.close();
	}
}