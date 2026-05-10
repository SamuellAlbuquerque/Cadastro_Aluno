package service;

import model.Aluno;
import repository.AlunoRepository;
import java.util.ArrayList;

public class AlunoService {

	private AlunoRepository repository = new AlunoRepository();

	
	public void cadastrarAluno(String nome, int idade, String turma) {
		Aluno novoAluno = new Aluno(0, nome, idade, turma);
		repository.salvar(novoAluno);
	}

	
	public ArrayList<Aluno> listarAlunos() {
		return repository.listarTodos();
	}

	
	public Aluno buscarAluno(String nome) {
		return repository.buscarPorNome(nome);
	}

	
	public boolean removerAluno(int id) {
		return repository.remover(id);
	}

	
	public boolean atualizarAluno(int id, String novoNome, int novaIdade, String novaTurma) {
		Aluno aluno = repository.buscarPorId(id);
		if (aluno == null) {
			return false;
		}
		aluno.setNome(novoNome);
		aluno.setIdade(novaIdade);
		aluno.setTurma(novaTurma);
		return true;
	}

	public int getTotalAlunos() {
		return repository.getTotalAlunos();
	}

}
