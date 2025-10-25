package lista_duplamente_encadeada;

public class ListaDuplamenteEncadeada {
	
	private Celula primeira = null;
	private Celula ultima = null;
	private int size = 0;
	
	//adicionaNoComeco(elemento) O(1)
	public void adicionaNoComeco(Object elemento) {
		Celula nova = new Celula(elemento, null, primeira);
		if (vazia()) {
			ultima = nova;
		}else {
			primeira.setAnterior(nova);
		}
		primeira = nova;
		
		size++;
	}
	
	//toString() O(N)
	@Override
	public String toString() {
		if (vazia()) {
			return "[]";
		}
		
		Celula atual = primeira;
		StringBuilder builder = new StringBuilder("[");
		for (int i = 0; i < size; i++) {
			builder.append(atual+",");
			atual = atual.getProximo();
		}
		builder.append("]");
		
		return builder.toString();
		
	}
	
	//adiciona(elemento) O(1)
	public void adiciona(Object elemento) {
		if (vazia()) {
			adicionaNoComeco(elemento);
		}else {
			Celula nova = new Celula(elemento, ultima, null);
			ultima.setProximo(nova);
			ultima = nova;
			size++;
		}
	}
	
	//posicaoValida O(1)
	private boolean posicaoValida(int posicao) {
		return posicao >= 0 && posicao < size;
	}
	
	//pegaCelula(posicao) otimizada O(N)
	public Celula pegaCelula(int posicao) {
		if (posicao < size / 2) {
			Celula atual = primeira;
			for (int i = 0; i < posicao; i++) {
				atual = atual.getProximo();
			}
			return atual;
		}else {
			Celula atual = ultima;
			for (int i = size - 1; i > posicao; i--) {
				atual = atual.getAnterior();
			}
			return atual;
		}
	}
	
	//adiciona(posicao, elemento) O(N)
	public void adiciona(int posicao, Object elemento) {
		if (!posicaoValida(posicao)) {
			throw new IllegalArgumentException("posicao invalida");
		}
		
		if (posicao == 0) {
			adicionaNoComeco(elemento);
		}else if(posicao == size) {
			adiciona(elemento);
		}else {
			Celula anterior = pegaCelula(posicao - 1);
			Celula nova = new Celula(elemento, anterior, anterior.getProximo());
			Celula proximo = anterior.getProximo();
			proximo.setAnterior(nova);
			anterior.setProximo(nova);
			size++;
		}

	}
	
	//remove(posicao) O(N)
	public void remove(int posicao) {
		if (vazia()) {
			//excecao
		}
		
		if (!posicaoValida(posicao)) {
			throw new IllegalArgumentException("posicao invalida");
		}
		
		if (posicao == 0) {
			removeDoComeco();
		}else if(posicao == size) {
			removeDoFim();
		}else {
			Celula anterior = pegaCelula(posicao - 1);
			Celula nova = anterior.getProximo();
			Celula proximo = nova.getProximo();
			
			anterior.setProximo(proximo);
			proximo.setAnterior(anterior);
			nova.setProximo(null);
			nova.setAnterior(null);
			
			size--;
		}

	}
	
	//removeFim() O(1)
	public void removeDoFim() {	
		if (vazia()) {
			//excecao
		}
		
		if (size == 1) {
			clear();
		}else {
			Celula penultimo = ultima.getAnterior();
			penultimo.setProximo(null);
			ultima.setAnterior(null);
			ultima = penultimo;
			size--;
		}
		
	}
	
	//remove(elemento) O(N)
	public boolean remove(Object elemento) {
		if (vazia()) {
			return false;
		}
		
		if (primeira.getElemento().equals(elemento)) { //O(1)
			removeDoComeco();
			return true;
		}
		
		Celula atual = primeira.getProximo();
		
		while(atual != null) {
			if (atual.getElemento().equals(elemento)) {
				Celula anterior = atual.getAnterior();
				Celula proximo = atual.getProximo();
				
				if (proximo != null) {
					proximo.setAnterior(anterior);
				}else {
					ultima = anterior;
				}
				
				size--;
				return true;
			}
			atual = atual.getProximo();
		}
		
		return false;
	}
	
	//indexOf(elemento) O(N)
	public int indexOf(Object elemento) {
		Celula atual = primeira;
		for (int i = 0; i < size; i++) {
			if (elemento == atual.getElemento()) {
				return i;
			}
			atual = atual.getProximo();
		}
		return -1;
	}
	
	//removeDoComeco() O(1)
	public void removeDoComeco() {
		if (vazia()) {
			//excecao
		}
		
		if (size == 1) {
			clear();
		}else {
			Celula nova = primeira;
			primeira = nova.getProximo();
			nova.setProximo(null);
			primeira.setAnterior(null);
			size--;
		}
	}
	
	//tamanho() O(1)
	public int tamanho() {
		return size;
	}
	
	//vazia() O(1)
	public boolean vazia() {
		return size == 0;
	}
	
	//contem(elemento) O(N)
	public boolean contem(Object elemento) {
		return indexOf(elemento) >= 0;
	}
	
	//clear() O(1)
	public void clear() {
		primeira = ultima = null;
		size = 0;
	}
}
