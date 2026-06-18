package laa;

public class AdicionarSimples {

	public static void main(String[] args) {
		int[] vetor = new int[5];
		vetor[0] = 10;
		vetor[1] = 20;
		vetor[2] = 30;
		
		int tamanhoAtual = 3;
		
		int novoElemento = 40;
		
		vetor[tamanhoAtual] = novoElemento;
		
		tamanhoAtual++;
		
		System.out.println("Vetor apos adicionar");
		for (int i = 0; i < tamanhoAtual; i++) {
			System.out.print(vetor[i] + " ");
		}
		

	}

}
