package Listas;

import java.util.ArrayList;

public class IntroListas {
	
	
	public static void main(String[] args) {
		
		
		//inicializacion
		//ArrayList<TIPO> nombre = new ArrayList<>();
		//TIPO es el tipo de la lista. Tiene que ser una clase, no puede ser int, debe ser Integer
		
		ArrayList<Integer> lista = new ArrayList<>();
		
		//en las listas size seria el length. No se llama length, se llama size. No me pregunteis por que
		System.out.println(lista.size());
		
		//la lista al contrario que el array se puede imprimir directamente
		System.out.println(lista);
		
		//metodos esenciales de la lista
		
		
		//ADD EL ADD POR DEFECTO AÑADE EN LA POSICION FINAL DE LA LISTA
		lista.add(4);
		lista.add(3);
		lista.add(2);
		lista.add(1);
		System.out.println(lista.size());
		System.out.println(lista);
		//pero no tiene por que
		//al add le puedes decir que te lo ponga en una posicion en concreto
		lista.add(2, 8);
		
		System.out.println(lista.size());
		System.out.println(lista);
		
		
		//GET EL GET ES PARA LEER DE UNA LISTA
		int a = lista.get(3); //int a = array[3];
		System.out.println(a);
		
		//SET EL SET ES PARA ESCRIBIR EN UNA LISTA
		int num = 789;
		lista.set(3, num); //ponme en la posicion 3, el numero
		//array[3] = num;
		System.out.println(lista);
		
		
		//REMOVE elimina una posicion de la lista
		
		lista.remove(1);
		System.out.println(lista.size());
		System.out.println(lista);

		
		
		//METODOS QUE MODIFICAN EL TAMAÑO DE LA LISTA (Y POR TANTO NO TIENEN EQUIVALENCIA CON EL ARRAY)
		//ADD(VALOR)
		//ADD(POSICION, VALOR)
		//REMOVE(POSICION)
		//REMOVE(VALOR)
		
		
		//METODOS QUE NO MODIFICAN EL TAMAÑO DE LA LISTA (Y POR TANTO TIENEN EQUIVALENCIA CON ARRAYS)
		//GET(POSICION)  =>   a = array[POSICION]
		//SET(POSICION, VALOR) =>  array[POSICION] = VALOR;  
		
	}

}
