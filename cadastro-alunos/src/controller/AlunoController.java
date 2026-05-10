package controller;

import model.Aluno;
import service.AlunoService;
import java.util.ArrayList;
import java.util.Scanner;

public class AlunoController {

	private AlunoService service = new AlunoService();
	private Scanner sc = new Scanner(System.in);

	public void iniciar() {

		int opcao = -1;

		while (opcao != 0) {

			System.out.println("===================================");
			System.out.println("  SISTEMA DE CADASTRO DE ALUNOS");
			System.out.println("===================================");
			System.out.println("  Prof. Antonio Henrique | Fuctura Tecnologia");
			System.out.println("  1. Cadastrar aluno");
			System.out.println("  2. Listar alunos");
			System.out.println("  3. Buscar aluno");
			System.out.println("  4. Remover aluno");
			System.out.println("  5. Atualizar aluno");
			System.out.println("  0. Sair");
			System.out.println("----------------------------------");
			System.out.print("  Escolha uma opcao: ");

			try {
				opcao = Integer.parseInt(sc.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("Opcao invalida, digite um numero!");
				opcao = -1;
				continue;
			}

			if (opcao == 1) {
				cadastrar();
			} else if (opcao == 2) {
				listar();
			} else if (opcao == 3) {
				buscar();
			} else if (opcao == 4) {
				remover();
			} else if (opcao == 5) {
				atualizar();
			} else if (opcao == 0) {
				System.out.println("Saindo do sistema...");
			} else {
				System.out.println("Opcao invalida!");
			}

			System.out.println();
		}
	}

	private void cadastrar() {
		System.out.println("\n-- Cadastrar Aluno --");

		try {
			System.out.print("Nome: ");
			String nome = sc.nextLine();

			System.out.print("Idade: ");
			int idade = Integer.parseInt(sc.nextLine());

			System.out.print("Turma: ");
			String turma = sc.nextLine();

			if (nome.isEmpty() || turma.isEmpty()) {
				System.out.println("Nome e turma nao podem ficar em branco!");
				return;
			}

			service.cadastrarAluno(nome, idade, turma);
			System.out.println("Aluno cadastrado com sucesso!");

		} catch (NumberFormatException e) {
			System.out.println("Erro: a idade precisa ser um numero inteiro.");
		}
	}

	private void listar() {
		System.out.println("\n-- Lista de Alunos --");

		ArrayList<Aluno> alunos = service.listarAlunos();

		if (alunos.size() == 0) {
			System.out.println("Nenhum aluno cadastrado.");
			return;
		}

		System.out.println("Total de alunos: " + service.getTotalAlunos());
		System.out.println();

		for (int i = 0; i < alunos.size(); i++) {
			Aluno a = alunos.get(i);
			System.out.println("ID: " + a.getId());
			System.out.println("Nome: " + a.getNome());
			System.out.println("Idade: " + a.getIdade());
			System.out.println("Turma: " + a.getTurma());
			System.out.println("----------");
		}
	}

	private void buscar() {
		System.out.println("\n-- Buscar Aluno --");

		if (service.getTotalAlunos() == 0) {
			System.out.println("Nenhum aluno cadastrado ainda.");
			return;
		}

		System.out.print("Digite o nome do aluno: ");
		String nome = sc.nextLine();

		Aluno aluno = service.buscarAluno(nome);

		if (aluno == null) {
			System.out.println("Aluno nao encontrado.");
		} else {
			System.out.println("Aluno encontrado!");
			System.out.println("ID: " + aluno.getId());
			System.out.println("Nome: " + aluno.getNome());
			System.out.println("Idade: " + aluno.getIdade());
			System.out.println("Turma: " + aluno.getTurma());
		}
	}

	private void remover() {
		System.out.println("\n-- Remover Aluno --");

		if (service.getTotalAlunos() == 0) {
			System.out.println("Nenhum aluno cadastrado. Nao ha nada para remover.");
			return;
		}

		try {
			System.out.print("Digite o ID do aluno que deseja remover: ");
			int id = Integer.parseInt(sc.nextLine());

			boolean removeu = service.removerAluno(id);

			if (removeu) {
				System.out.println("Aluno removido com sucesso!");
			} else {
				System.out.println("Nao foi encontrado nenhum aluno com o ID " + id + ".");
			}

		} catch (NumberFormatException e) {
			System.out.println("Erro: o ID precisa ser um numero inteiro.");
		}
	}

	private void atualizar() {
		System.out.println("\n-- Atualizar Aluno --");

		if (service.getTotalAlunos() == 0) {
			System.out.println("Nenhum aluno cadastrado.");
			return;
		}

		try {
			System.out.print("Digite o ID do aluno que deseja atualizar: ");
			int id = Integer.parseInt(sc.nextLine());

			System.out.print("Novo nome: ");
			String nome = sc.nextLine();

			System.out.print("Nova idade: ");
			int idade = Integer.parseInt(sc.nextLine());

			System.out.print("Nova turma: ");
			String turma = sc.nextLine();

			boolean atualizou = service.atualizarAluno(id, nome, idade, turma);

			if (atualizou) {
				System.out.println("Dados atualizados com sucesso!");
			} else {
				System.out.println("Aluno com ID " + id + " nao encontrado.");
			}

		} catch (NumberFormatException e) {
			System.out.println("Erro: ID e idade precisam ser numeros inteiros.");
		}
	}

}
