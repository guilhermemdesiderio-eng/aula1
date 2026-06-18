package laa;
import java.util.ArrayList;

public class RemoveComArrayList {

	public static void main(String[] args) {
		
        ArrayList<Integer> numeros = new ArrayList<>();
		numeros.add(10);
		numeros.add(20);
		numeros.add(30);
		numeros.add(40);
		
		numeros.remove(Integer.valueOf(20));
		
		System.out.println("Lista apos o remove: " + numeros);
		
		

	}

}
