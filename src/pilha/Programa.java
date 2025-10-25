package pilha;

public class Programa {
	public static void main(String[] args) {
		Pilha pilha = new Pilha();
		
		System.out.println(pilha.vazia());
		System.out.println(pilha);
		pilha.insere("lucas");
		System.out.println(pilha);
		pilha.insere("italo");
		System.out.println(pilha);
		pilha.insere("junior");
		System.out.println(pilha);
		
		pilha.remove();
		System.out.println(pilha);
		System.out.println(pilha.vazia());
		pilha.remove();
		System.out.println(pilha);
		pilha.remove();
		System.out.println(pilha);
		System.out.println(pilha.vazia());
	}
}
