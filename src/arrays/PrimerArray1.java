package arrays;

import java.util.Scanner;

public class PrimerArray1 {
	
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		int k = sc.nextInt();
		
		int[] a = new int[k];
		
		//FOR DE OMPLIR L'ARRAY
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
		//FIN
		
		
		int n = sc.nextInt();
		
		//FOR DE IMPRIMIR L'ARRAY
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		
		System.out.println(a[n]);
		
		
		
		
		
	}

}
