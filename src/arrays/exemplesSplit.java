package arrays;
import java.util.Scanner;

public class exemplesSplit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		/*
		 * 	EXEMPLE 1: Split de quelcom que entra per teclat
		 */
		
		String text = sc.nextLine();
		
		// Aquí "declarem" l'array primer i després li assignem el contingut 
		String [] paraules = new String[5];
		paraules = text.split(" ");
		
		// Aquí, directament el creem i li assignem el contingut
		String [] paraules2 = text.split(" ");
		
		for(int i=0;i<paraules.length;i++) {
			System.out.println(paraules[i]);
		}		
		
		/*************************************************************************/

		/*
		 * 	EXEMPLE 2: Split d'una variable ja coneguda i ús de for-each
		 */
		
		String notes = "10,8.5,4.0,4.2,5.9,3,7.5";
		String [] arrNotes = notes.split(",");
		
		// Atenció aquest bucle és un for-each. Cal llegir-lo com:
		// Per cada element que hi ha a l'array 'arrNotes', faràs una volta al bucle, i per cada volta assignaràs 
		// un dels valors de l'array a dins de la variable "nota". De manera que a cada volta que facis al bucle, la  
		// variable "nota" anirà agafant cada valor que toqui. La 1a volta => primer valor, 2a volta => 2n valor,...		
		// La variable 'nota' només té validesa dins del bucle. Un cop s'acaba, és eliminada.
		for(String nota: arrNotes) {
			// ==> El bucle comença amb el primer valor d'arrNotes i acaba automàticament quan arriba a l'últim valor.
			System.out.println("Aquí tens un " + nota);
		}
				
		sc.close();
	}
}