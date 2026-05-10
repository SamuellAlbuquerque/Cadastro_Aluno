package repository;

import model.Aluno;
import java.util.ArrayList;

public class AlunoRepository {

	private ArrayList<Aluno> listaAlunos = new ArrayList<Aluno>();
	private int proximoId = 1;

	public void salvar(Aluno aluno) {
		aluno = new Aluno(proximoId, aluno.getNome(), aluno.getIdade(), aluno.getTurma());
		listaAlunos.add(aluno);
		proximoId++;
	}

	public ArrayList<Aluno> listarTodos() {
		return listaAlunos;
	}

	public Aluno buscarPorNome(String nome) {
		for (int i = 0; i < listaAlunos.size(); i++) {
			if (listaAlunos.get(i).getNome().equalsIgnoreCase(nome)) {
				return listaAlunos.get(i);
			}
		}
		return null;
	}

	public Aluno buscarPorId(int id) {
		for (int i = 0; i < listaAlunos.size(); i++) {
			if (listaAlunos.get(i).getId() == id) {
				return listaAlunos.get(i);
			}
		}
		return null;
	}

	public boolean remover(int id) {
		Aluno aluno = buscarPorId(id);
		if (aluno != null) {
			listaAlunos.remove(aluno);
			return true;
		}
		return false;
	}

	public int getTotalAlunos() {
		return listaAlunos.size();
	}

}
