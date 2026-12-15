package Listas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Dominados {
	
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		
		int n = sc.nextInt();
		sc.nextLine();
		String[] nombres = sc.nextLine().split(" ");
		
		//COMO CONVERTIR UN ARRAY A LISTA
		ArrayList<String> listaNombres = new ArrayList<>(Arrays.asList(nombres));
		
		ArrayList<Integer> listapchicos = new ArrayList<>();
		for(int i=0;i<n;i++) {
			int a = sc.nextInt();
			listapchicos.add(a);
		}
		
		ArrayList<Integer> listapchicas = new ArrayList<>();
		for(int i=0;i<n;i++) {
			int b = sc.nextInt();
			listapchicas.add(b);
		}
		
		
//		System.out.println(listaNombres);
//		System.out.println(listapchicos);
//		System.out.println(listapchicas);
		
		ArrayList<String> dominados = new ArrayList<String>();
		for(int i=0;i<n;i++) {
			
			///COMPARAR PUNTOS CHICOS Y CHICAS
			//SI CHICAS > CHICOS
			//METER AL CHICO EN LA LSITA DE DOMINADOS
			if(listapchicos.get(i)<listapchicas.get(i)) { //if(chicos[i]<chicas[i])
				dominados.add(listaNombres.get(i)); //metemos en la lista de dominados nombre[i]
			}
		}
		
		System.out.println(dominados);
		if(dominados.size() == listaNombres.size()) {
			System.out.println("TEORIA CONFIRMADA");
		}else {
			System.out.println("TEORIA FALSA");
		}
		
	}

}
