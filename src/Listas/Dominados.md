# Dominados — Exercici: comparar llistes posició a posició

[🏠 Índex](../../README.md) · [📦 Paquet](README.md) · [⬅️ Anterior](LlistesStrings.md)

Fitxer: `src/Listas/Dominados.java`

> [!NOTE]
> Fa servir les llistes de [IntroListas](IntroListas.md), el `split` de [exemplesSplit](../arrays/exemplesSplit.md) i el `sc.nextLine()` solt de [TuAmigoElScanner](../elScanner/TuAmigoElScanner.md).

---

## 🎯 Què ha de fer

L'entrada té aquest format:

1. Un número **`n`**: quantes parelles hi ha.
2. Una línia amb **`n` noms** (els nois), separats per espais.
3. **`n` números**: els punts de cada noi.
4. **`n` números**: els punts de cada noia.

Les dades van **en ordre**: la posició 0 de cada llista és la mateixa parella, la posició 1 la següent, etc.

Un noi està **dominat** si la seva parella té **més punts** que ell. S'ha d'escriure la llista de dominats i:
- `TEORIA CONFIRMADA` si **tots** els nois estan dominats;
- `TEORIA FALSA` si n'hi ha algun que no.

---

## El codi

```java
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
```

**Exemples d'execució:**

| Entrada | Sortida |
|---------|---------|
| `3`<br/>`Juan Pedro Luis`<br/>`5 7 2`<br/>`8 3 9` | `[Juan, Luis]`<br/>`TEORIA FALSA` |
| `2`<br/>`Ana Pep`<br/>`1 2`<br/>`5 6` | `[Ana, Pep]`<br/>`TEORIA CONFIRMADA` |

---

## 1️⃣ Llegir `n` i la línia de noms

```java
		int n = sc.nextInt();
		sc.nextLine();
		String[] nombres = sc.nextLine().split(" ");
```

- `sc.nextLine();` **solt**: després d'un `nextInt()` queda un `Enter` pendent. Si no el "netegem", el següent `nextLine()` llegiria una línia buida. Mira l'explicació a [TuAmigoElScanner](../elScanner/TuAmigoElScanner.md).
- `sc.nextLine().split(" ")` → **en una sola línia**: llegeix la línia sencera i la talla per espais ([exemplesSplit](../arrays/exemplesSplit.md)).

```
   "Juan Pedro Luis".split(" ")   →   nombres = ["Juan", "Pedro", "Luis"]
```

> [!NOTE]
> `sc.nextLine().split(" ")` és el mateix que fer-ho en dues línies:
> ```java
> String linia = sc.nextLine();
> String[] nombres = linia.split(" ");
> ```

## 2️⃣ Convertir l'array en llista

```java
		//COMO CONVERTIR UN ARRAY A LISTA
		ArrayList<String> listaNombres = new ArrayList<>(Arrays.asList(nombres));
```

`split` dona un **array**, però volem una **llista**. Aquesta línia és la "fórmula" per convertir-ho:

| Tros | Què fa |
|------|--------|
| `Arrays.asList(nombres)` | Agafa l'array i en fa una "vista" de llista |
| `new ArrayList<>( ... )` | Crea una `ArrayList` nova **amb els mateixos elements** |

> [!NOTE]
> Cal `import java.util.Arrays;` (amb **s** al final: és una altra eina, no és `ArrayList`).

## 3️⃣ Llegir els punts en dues llistes

```java
		ArrayList<Integer> listapchicos = new ArrayList<>();
		for(int i=0;i<n;i++) {
			int a = sc.nextInt();
			listapchicos.add(a);
		}
```

Una llista **buida** que es va omplint amb `add` a cada volta. A diferència d'un array, **no cal dir la mida** en crear-la: creix sola.

El mateix es fa amb `listapchicas`. Amb l'exemple 1:

```
   posició:            0        1        2
   listaNombres  →  [ Juan,   Pedro,   Luis ]
   listapchicos  →  [   5,      7,       2  ]
   listapchicas  →  [   8,      3,       9  ]
```

> [!TIP]
> Les línies amb `//` davant (`//		System.out.println(listaNombres);`...) són `println` **comentats**: serveixen per comprovar que s'ha llegit bé mentre fas l'exercici, i quan funciona es comenten perquè no surtin a la sortida final.

---

## 4️⃣ Comparar posició a posició

```java
		ArrayList<String> dominados = new ArrayList<String>();
		for(int i=0;i<n;i++) {
			
			///COMPARAR PUNTOS CHICOS Y CHICAS
			//SI CHICAS > CHICOS
			//METER AL CHICO EN LA LSITA DE DOMINADOS
			if(listapchicos.get(i)<listapchicas.get(i)) { //if(chicos[i]<chicas[i])
				dominados.add(listaNombres.get(i)); //metemos en la lista de dominados nombre[i]
			}
		}
```

Un sol `for` recorre les **tres llistes alhora**, perquè la mateixa `i` és la mateixa parella a totes tres.

| `i` | Noi | `chicos.get(i)` | `chicas.get(i)` | `<` ? | `dominados` |
|:---:|-----|:---------------:|:---------------:|:-----:|-------------|
| 0 | Juan | 5 | 8 | ✅ | `[Juan]` |
| 1 | Pedro | 7 | 3 | ❌ | `[Juan]` |
| 2 | Luis | 2 | 9 | ✅ | `[Juan, Luis]` |

> [!NOTE]
> Els comentaris `//if(chicos[i]<chicas[i])` i `//metemos en la lista de dominados nombre[i]` mostren com seria **amb arrays**. `lista.get(i)` és l'equivalent de `array[i]`.

> [!NOTE]
> `new ArrayList<String>()` (amb el tipus repetit) i `new ArrayList<>()` (amb `<>` buit) fan el mateix.

---

## 5️⃣ La conclusió

```java
		System.out.println(dominados);
		if(dominados.size() == listaNombres.size()) {
			System.out.println("TEORIA CONFIRMADA");
		}else {
			System.out.println("TEORIA FALSA");
		}
```

Si a la llista de dominats hi ha **tants noms com nois en total**, vol dir que **tots** estan dominats.

| Exemple | `dominados.size()` | `listaNombres.size()` | Resultat |
|---------|:------------------:|:---------------------:|----------|
| 1 | 2 | 3 | `TEORIA FALSA` |
| 2 | 2 | 2 | `TEORIA CONFIRMADA` |

> [!TIP]
> Es podria comparar també amb `n`: `dominados.size() == n`. Dona el mateix si la línia de noms té exactament `n` noms.

---

## ✅ Resum

- Després d'un `nextInt()`, abans d'un `nextLine()` → `sc.nextLine();` solt.
- Array → llista: `new ArrayList<>(Arrays.asList(array))`.
- Llista buida + `add` dins d'un `for` → no cal saber la mida.
- Diverses llistes amb dades **en el mateix ordre** → un sol `for` i `get(i)` a totes.
- Per saber si **tots** compleixen una cosa: comptar els que la compleixen i comparar amb el total.
