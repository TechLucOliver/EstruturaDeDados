package pilha;

import lista_encadeada.ListaEncadeada;

public class Pilha {
	
	private ListaEncadeada nomes = new ListaEncadeada();
	
	//insere
	public void insere(String nome) {
		if (nomes.vazia()) {
			nomes.adicionaNoComeco(nome);
		}else {
			nomes.adiciona(nome);
		}
	}
	
	//remove
	public void remove() {
		if (nomes.vazia()) {
			//excecao
		}
		
		if (nomes.tamanho() == 1) {
			nomes.clear();
		}else {
			nomes.remove(nomes.tamanho() - 1);
		}
	}
	
	//vazia
	public boolean vazia() {
		return nomes.vazia();
	}
	
	//toString
	@Override
	public String toString() {
		return nomes.toString();
	}
	
}
