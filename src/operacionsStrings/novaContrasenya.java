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
				
		//  if actual == nova    <=== ERRROR! NO PUC COMPARAR STRINGS AMB L'OPERADOR ==
		/*
		 * Comprovem que la 'nova' contrasenya sigui diferent a 'l'actual'
		 */
		if (actual.equals(nova)) {
			System.out.println("Error, has de posar una contrasenya diferent");
			
		} else {
			
			System.out.println("Contrasenyes diferents, seguim amb la validació");
			
			/*
			 * Comprovem que la longitud de la nova constrasenya sigui d'almenys 8 caràcters
			 */
			if (nova.length() < 8) {
				System.out.println("Contrasenya massa curta");
				
			} else {
				
				System.out.println("Longitud vàlida. Seguim...");
				
				/*
				 * Comprovem que no hi hagi espais en blanc al principi ni al final
				 */
				if( nova.length() != nova.strip().length() ) {
					System.out.println("Error, hi ha espais en blanc");
					
				} else {
					
					System.out.println("Sense espais. Seguim");
					
					/*
					 * Comprovem que hi hagi almenys 1 majúscula, 1 minúscula i un caràcter numèric
					 * Fem un bucle i revisem, caràcter a caràcter
					 * Crearem 3 variables booleanes que canviaran a True dins del bucle quan trobin 
					 * els valors que representen
					 */
					
					boolean maj=false , min=false , num=false;
					int llarg = nova.length();
					
					for (int i=0; i<llarg; i++) {
						// Ara mirarem, posició per posició, cada caràcter per veure si compleix alguna condició
						
						Character lletra = nova.charAt(i);
												
						if (Character.isUpperCase(lletra))	{	
							maj = true;		
						}
						if (Character.isLowerCase(lletra))	{	
							min = true;		
						}
						if (Character.isDigit(lletra))	{	
							num = true;		
						}
							
					}
					if (maj == true && min == true && num == true) {
						System.out.println("Tot correcte. Contrasenya canviada.");
					}					
					else {
						System.out.println("Error, et falta una majúscula, o una minúscula o un dígit");
					}
				}
			}
		}
		
		sc.close();
	}
}
