package laa;

public class VetorOrdem {

	public static void main(String[] args) {
		String[] nomes = {"ana", "Bruno", "Carlos", "Diana"};
		
		System.out.println("Vetor na ordem inversa: ");
		for(int i = nomes.length - 1; i >= 0; i--) {
			System.out.println(nomes[i]);
		}
		

	}

}
