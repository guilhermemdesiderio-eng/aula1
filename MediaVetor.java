package laa;

public class MediaVetor {

	public static void main(String[] args) {
		double[] notas = {7.5,8.0,6.5,9.0};
		double soma = 0;
		
		for (int i = 0; i < notas.length; i++) {
			soma += notas[i];
			
		}
		
		double media = soma / notas.length;
		System.out.println("A média do aluno é: " + media);
	}

}
