package fila;

public class Programa {
	public static void main(String[] args) {
		Fila fila = new Fila();
		
		System.out.println(fila);
		fila.insere("lucas");
		System.out.println(fila);
		fila.insere("titalo");
		System.out.println(fila);
		fila.insere("mauricio");
		System.out.println(fila);
		
		fila.remove();
		System.out.println(fila);
		
		fila.remove();
		System.out.println(fila);
		
		fila.remove();
		System.out.println(fila);
		
		
	}
}
