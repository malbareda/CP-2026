package arrays;

import java.util.Random;
import java.util.Scanner;

public class IntroArrays {

	public static void main(String[] args) {

		// Declaracio Arrays
		// tipus[] nomVariable = new tipus[MIDA]
		int[] array = new int[10];

		System.out.println(array);

		// ESCRIBIR
		array[0] = 7;
		array[6] = 1234;
		// peta
		// array[10] = -35;
		// array[-1] = -35;

		// LEER
		System.out.println(array[0]);

		System.out.println("-----------");
		// LLEGIR L'ARRAY SENCER
		// RECORRER
		// for dels arrays, el 99.9% seran aixi (o al reves)
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}

		// ESCRIURE L'ARRAY SENCER

		System.out.println("-------------");
		// Valors Randoms
		Random r = new Random();
		for (int i = 0; i < array.length; i++) { // Copypaste value!
			array[i] = r.nextInt(0, 10);// genera'm un numero aleatori entre 0 i 10 (10 no compta)
		}

		// tornem a llegir per veure que s'ha escrit be
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}

		System.out.println("--------------");

		Scanner sc = new Scanner(System.in);
		// Valors de Teclat
		for (int i = 0; i < array.length; i++) {
			array[i] = sc.nextInt();
		}

		// tornem a llegir per veure que s'ha escrit be
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}

	}

}
