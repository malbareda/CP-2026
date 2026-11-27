package operacionsStrings;

import java.util.Scanner;

public class novaContrasenya {

	public static void main(String[] args) {
		/*
		 *  Crea un programa que et demana que escriguis una contrasenya i et valida si compleix
		 *  amb tots els requisits necessaris de seguretat. Per exemple:
		 *  - que tingui una longitud mínim de 8 caràcters
		 *  - que tingui almenys un caràcter en minúscules 
		 *  - que tingui almenys un caràcter en majúscules
		 *  - que tingui almenys un dígit numèric
		 *  - que NO tingui espais en blanc, ni al principi ni al final
		 *  - que sigui DIFERENT a la contrassenya actual
		 *  
		 *  Per fer tot això necessitem fer OPERACIONS AMB STRINGS. 
		 *  
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Escriu la contrasenya actual: ");
		String actual = sc.nextLine();  // Sabadell123
		
		System.out.println("Escriu la nova contrasenya: ");
		String nova = sc.nextLine();	// sabadell123
				
		//  if actual == nova    <=== ERRROR!
		if (actual.equals(nova)) {
			System.out.println("Error, has de posar una contrasenya diferent");
		} else {
			System.out.println("Contrasenyes diferents, seguim amb la validació");
			if (nova.length() < 8) {
				System.out.println("Contrasenya massa curta");
			} else {
				System.out.println("Longitud vàlida. Seguim...");
				if( nova.length() != nova.strip().length() ) {
					System.out.println("Error, hi ha espais en blanc");
				} else {
					System.out.println("Sense espais. Seguim");
					
				}
			}
		}
		
		
		sc.close();

	}

}
