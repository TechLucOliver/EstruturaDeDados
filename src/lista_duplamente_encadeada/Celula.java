package lista_duplamente_encadeada;

public class Celula {
	
	private Object elemento;
	private Celula proximo;
	private Celula anterior;
	
	public Celula(Object elemento, Celula anterior, Celula proximo) {
		this.elemento = elemento;
		this.anterior = anterior;
		this.proximo = proximo;
	}
	
	public Celula getAnterior() {
		return anterior;
	}

	public void setAnterior(Celula anterior) {
		this.anterior = anterior;
	}


	public Celula getProximo() {
		return proximo;
	}

	public void setProximo(Celula proximo) {
		this.proximo = proximo;
	}

	public Object getElemento() {
		return elemento;
	}
	
	@Override
	public String toString() {
		return elemento.toString();
	}
}

