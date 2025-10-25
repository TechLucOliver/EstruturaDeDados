package fila;

import lista_encadeada.ListaEncadeada;

public class Fila {
	 
	private ListaEncadeada nomes = new ListaEncadeada();
	
	//insere
	public void insere(String nome) {
		nomes.adiciona(nome);
	}
	
	//remove
	public void remove() {
		if (vazia()) {
			//excecao
		}
		
		nomes.removeDoComeco();
	}
	
	//vazia
	public boolean vazia() {
		return nomes.vazia();
	}
	
	@Override
	public String toString() {
		return nomes.toString();
	}
}
