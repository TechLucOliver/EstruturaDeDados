package lista_encadeada;

public class ListaEncadeada {
	
	private Celula primeira = null;
	private Celula ultima = null;
	private int size = 0;
	
	//adicionaNoComeco(elemento) O(1)
	public void adicionaNoComeco(Object elemento) {
		Celula nova = new Celula(elemento, primeira);
		primeira = nova;
		if (size == 0) {
			ultima = nova;
		}
		size++;
	}
	
	//toString() O(N)
	@Override
	public String toString() {
		if (size == 0) {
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
		if (size == 0) {
			adicionaNoComeco(elemento);
		}else {
			Celula nova = new Celula(elemento, null);
			ultima.setProximo(nova);
			ultima = nova;
			size++;
		}
	}
	
	//posicaoValida O(1)
	private boolean posicaoValida(int posicao) {
		return posicao >= 0 && posicao < size;
	}
	
	//pegaCelula(posicao) O(N)
	public Celula pegaCelula(int posicao) {		
		Celula atual = primeira;
		for (int i = 0; i < posicao; i++) {
			atual = atual.getProximo();
		}
		return atual;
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
			Celula nova = new Celula(elemento, anterior.getProximo());
			anterior.setProximo(nova);
			size++;
		}

	}
	
	//remove(posicao) O(N)
	public void remove(int posicao) {
		if (size == 0) {
			//excecao
		}
		
		if (!posicaoValida(posicao)) {
			throw new IllegalArgumentException("posicao invalida");
		}
		
		if(posicao == 0) {
			removeDoComeco();
		}else if(posicao == size) {
			removeDoFim();
		}else {
			Celula anterior = pegaCelula(posicao - 1);
			Celula nova = anterior.getProximo();
			
			anterior.setProximo(nova.getProximo());
			nova.setProximo(null);
			
			size--;
		}

	}
	
	//remove(elemento) O(N)
	public boolean remove(Object elemento) {
		if (!contem(elemento)) {//O(N) + O(N)
			return false;
		}
		
		if (primeira.getElemento().equals(elemento)) { //O(1)
			removeDoComeco();
			return true;
		}
		
		Celula atual = primeira.getProximo();
		Celula anterior = primeira;
		
		while(atual != null) {
			if (atual.getElemento().equals(elemento)) {
				anterior.setProximo(atual.getProximo());
				
				if (atual == ultima) {
					ultima = anterior;
				}
				
				size--;
				return true;
			}
			
			anterior = atual;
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
		if (size == 0) {
			//excecao
		}
		
		if (size == 1) {
			clear();
		}else {
			Celula nova = primeira;
			primeira = nova.getProximo();
			nova.setProximo(null);
			size--;
		}
	}
	
	//removeDoFim() O(N)
	public void removeDoFim() {
		if (vazia()) { 
			//excecao
		}
		
		if (size == 1) {
			clear(); 
		}else {
			Celula anterior = pegaCelula(indexOf(ultima) - 1);
			anterior.setProximo(null);
			size--;
		}
		
		
	}
	
	//tamanho O(1)
	public int tamanho() {
		return size;
	}
	
	//vazia O(1)
	public boolean vazia() {
		return size == 0;
	}
	
	//contem(elemento) O(N)
	public boolean contem(Object elemento) {
		return indexOf(elemento) >= 0;
	}
	
	//clear O(1)
	public void clear() {
		primeira = ultima = null;
		size = 0;
	}

	
	
}

