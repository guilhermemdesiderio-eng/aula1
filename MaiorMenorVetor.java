package laa;

public class MaiorMenorVetor {
	public static void main(String[] args) {
		int[] numeros = {12,45,7,91,23,54};
		
		int maior = numeros[0];
		int menor = numeros[0];
		
		for (int i = 1; i < numeros.length; i++) {
			if (numeros[i] > maior) {
				maior = numeros[i];
			}
			if (numeros[i] < menor) {
				menor = numeros[i];
			}
		}
		
		System.out.println("O maior valor encontrado é: " + maior);
		System.out.println("O menor valor encontrado é: " + menor);  

		
} 

}
