package vetor;

import java.util.Arrays;

public class Vetor {
	private Aluno[] alunos = new Aluno[100];
	private int totalDeAlunos = 0;
	
	//garanteEspaco() O(N)
	private void garanteEspaco() {
		if (totalDeAlunos == alunos.length) {
			Aluno[] novoArray = new Aluno[alunos.length * 2];
			for (int i = 0; i < alunos.length; i++) {
				novoArray[i] = alunos[i];
			}
			alunos = novoArray; 
		}
		
	}
	
	// adiciona(aluno) O(N) / O(1)
	public void adiciona(Aluno aluno) {
		garanteEspaco();
		alunos[totalDeAlunos] = aluno;
		totalDeAlunos++;
	}
	
	//posicaoValida(posicao) O(1)
	private boolean posicaoValida(int posicao) { 
		return posicao >= 0 && posicao <= alunos.length;
	}
	
	//posicaoOcupada(posicao) O(1)
	private boolean posicaoOcupada(int posicao) {
		return posicao >= 0 && posicao < totalDeAlunos;
	}
	
	// adiciona(posicao, aluno) O(N)
	public void adiciona(int posicao, Aluno aluno) {
		if (!posicaoValida(posicao)) {
			throw new IllegalArgumentException("posicao invalida");
		}
		
		garanteEspaco();
		
		for (int i = posicao; i < totalDeAlunos; i++) {
			alunos[i+1] = alunos[i];
		}
		alunos[posicao] = aluno;
		totalDeAlunos++;
	}
	
	// remove(posicao) O(N)
	public void remove(int posicao) {
		for (int i = posicao; i < totalDeAlunos - 1; i++) {
			alunos[i] = alunos[i+1];
		}
		totalDeAlunos--;
		alunos[totalDeAlunos] = null;
	}

	// get(posicao) O(1)
	public Aluno pega(int posicao) {
		if (!posicaoOcupada(posicao)) {
			throw new IllegalArgumentException("posicao invalida");
		}
		return alunos[posicao];
	}

	// contem(aluno) O(N)
	public boolean contem(Aluno aluno) {
		for (int i = 0; i < totalDeAlunos; i++) {
			if (aluno.equals(alunos[i])) {
				return true;
			}
		}
		return false;
	}

	// toString O(N)
	public String toString() {
		return Arrays.toString(alunos);
	}

	// tamanho O(1)
	public int tamanho() {
		return totalDeAlunos;
	}
	
	//isEmpty O(1)
	public boolean vazia() {
		return totalDeAlunos == 0;
	}
}
