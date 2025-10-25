package lista_duplamente_encadeada;

public class Program {

	public static void main(String[] args) {
		ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();
		
		System.out.println(lista);
		lista.adicionaNoComeco("lucas");
		System.out.println(lista);
		lista.adicionaNoComeco("italo");
		System.out.println(lista);
		lista.adicionaNoComeco("junior");
		System.out.println(lista);
		
		lista.adiciona("mauricio");
		System.out.println(lista);
		lista.adiciona("leo");
		System.out.println(lista);
		
		lista.adiciona(4, "maria");
		System.out.println(lista);
		
		lista.adiciona(2, "duda");
		System.out.println(lista);
		
		System.out.println(lista.vazia());
		
		System.out.println(lista.contem("maria"));
		
		System.out.println(lista.contem("bob"));
		
		lista.remove(1);
		System.out.println(lista);
		
		lista.removeDoComeco();
		System.out.println(lista);
		
		lista.removeDoComeco();
		System.out.println(lista);
		
		lista.adiciona("mauricio");
		System.out.println(lista);
		
		lista.remove("mauricio");
		System.out.println(lista);
		
		//lista.clear();
		lista.removeDoFim();
		System.out.println(lista);
	}

}
