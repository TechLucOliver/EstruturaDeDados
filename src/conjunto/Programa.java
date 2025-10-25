package conjunto;

public class Programa {
	public static void main(String[] args) {
//		String palavra = "abcdefghijklmnopqrstuvwxyz";
//		
//		//System.out.println(palavra.length());
//		for (int i = 0; i < palavra.length(); i++) {
//			System.out.println((int)palavra.charAt(i) % 26);
//		}
		
		Conjunto conjunto = new Conjunto();
		
		conjunto.adiciona("lucas");
		System.out.println(conjunto);
		
		conjunto.adiciona("mauricio");
		System.out.println(conjunto);
		
		conjunto.adiciona("italo");
		System.out.println(conjunto);
	
		conjunto.adiciona("junior");
		System.out.println(conjunto);
		
		conjunto.adiciona("luan");
		System.out.println(conjunto);
		
		conjunto.adiciona("junior");
		System.out.println(conjunto);
		
		conjunto.remove("luan");
		System.out.println(conjunto);
	}
}
