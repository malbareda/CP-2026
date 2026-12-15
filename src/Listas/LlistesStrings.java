package Listas;

import java.util.ArrayList;

public class LlistesStrings {
	
	public static void main(String[] args) {
		
		
		ArrayList<String> ls = new ArrayList<>();
		
		ls.add("Monitor Grande");
		ls.add("Plata");
		ls.add("Coche");
		ls.add("Cafe");
		ls.add("Niebla");
		
		System.out.println(ls);
		
		ls.add(0,"Rapido");
		
		System.out.println(ls);
		
		
		
		//remove cuando tienes valores
		
		//cuando tengo valores peudo borrar por indice...
		ls.remove(0);
		//pero tambien por valor
		ls.remove("Plata");
		System.out.println(ls);
		
		
		ls.add(0,"Plata");
		ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");
		System.out.println(ls);
		ls.remove("Plata");//el remove solo borra la primera que se encuentra
		System.out.println(ls);
		
		//el metodo remove devuelve un booleano si se ha borrado o no
		
		boolean a = ls.remove("Platano");
		System.out.println(a);
		
		
		//si quisieramos borrar TODOS los Plata de una lista como lo hariamos?
		while(ls.remove("Plata")); //jodidamente elegante
		System.out.println(ls); //me quedé sin plata. Marc López - 2026
		
		
		//CONTAINS
		
		System.out.println(ls.contains("Dia Soleado"));
		
	}

}
