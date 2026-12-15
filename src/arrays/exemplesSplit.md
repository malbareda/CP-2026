# exemplesSplit — Trossejar un text amb `split()` i el bucle for-each

[🏠 Índex](../../README.md) · [📦 Paquet](README.md) · [⬅️ Anterior](PrimerArray1.md) · [Següent ➡️](../Listas/IntroListas.md)

Fitxer: `src/arrays/exemplesSplit.java`

---

## El codi

```java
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
```

**Exemple d'execució** (escric `hola que tal estas avui amics`):

```
hola
que
tal
estas
avui
amics
Aquí tens un 10
Aquí tens un 8.5
Aquí tens un 4.0
Aquí tens un 4.2
Aquí tens un 5.9
Aquí tens un 3
Aquí tens un 7.5
```

---

## ✂️ Què fa `split()`

`text.split(SEPARADOR)` **talla** un String per on hi hagi el separador i posa cada tros en una casella d'un **array de Strings** (`String[]`).

```
   text = "hola que tal estas avui amics"

   text.split(" ")    ← talla per cada espai
          │
          ▼
   posició:    0        1       2       3        4        5
            ┌────────┬───────┬───────┬────────┬────────┬─────────┐
            │ "hola" │ "que" │ "tal" │ "estas"│ "avui" │ "amics" │
            └────────┴───────┴───────┴────────┴────────┴─────────┘
   length = 6
```

> [!NOTE]
> El separador **desapareix**: cap tros conté l'espai. I l'array té **tantes caselles com trossos** hi hagi (aquí 6), **no cal saber-ho abans**.

---

## 1️⃣ Exemple 1: split del que entra per teclat

```java
		String text = sc.nextLine();
```

Es llegeix **tota la línia** amb `nextLine()` (amb `nextInt()` o `next()` només s'agafaria una paraula).

### Dues maneres de guardar el resultat

```java
		// Aquí "declarem" l'array primer i després li assignem el contingut 
		String [] paraules = new String[5];
		paraules = text.split(" ");
		
		// Aquí, directament el creem i li assignem el contingut
		String [] paraules2 = text.split(" ");
```

| Manera | Codi | |
|--------|------|---|
| En dos passos | `String[] paraules = new String[5];` i després `paraules = text.split(" ");` | Funciona |
| Directament | `String[] paraules2 = text.split(" ");` | ✅ La recomanada |

> [!IMPORTANT]
> A la primera manera, l'array de **5** caselles que crea `new String[5]` **es llença**: `split` en crea un de **nou**, amb **tantes caselles com paraules**, i `paraules` passa a ser aquest nou. Per això, amb 6 paraules, `paraules.length` val **6**, no 5. El `new String[5]` no serveix de res: amb `split` no cal reservar la mida.

> [!NOTE]
> `paraules2` es crea però **no es fa servir** (només serveix d'exemple de la segona manera). Eclipse l'avisa en groc.

> [!NOTE]
> `String [] paraules` (amb espai) i `String[] paraules` (sense espai) són el mateix.

### Recórrer-lo

```java
		for(int i=0;i<paraules.length;i++) {
			System.out.println(paraules[i]);
		}
```

El `for` de recórrer de sempre ([IntroArrays](IntroArrays.md)): imprimeix una paraula per línia.

> [!WARNING]
> Si escrius **dos espais seguits** (`hola  que`), entre els dos espais hi ha un tros **buit** (`""`) i surt una línia en blanc. `split(" ")` talla per **cada** espai.

---

## 2️⃣ Exemple 2: split amb comes

```java
		String notes = "10,8.5,4.0,4.2,5.9,3,7.5";
		String [] arrNotes = notes.split(",");
```

El separador pot ser **qualsevol text**. Aquí es talla per les **comes**:

```
   "10,8.5,4.0,4.2,5.9,3,7.5".split(",")
       →  ["10", "8.5", "4.0", "4.2", "5.9", "3", "7.5"]     (7 caselles)
```

> [!WARNING]
> Els trossos són **Strings**, no números: `"8.5"` és **text**. No es poden sumar directament (`"8.5" + "4.0"` → `"8.54.0"`, es concatenen). Per convertir-los en número: `Double.parseDouble(nota)` (o `Integer.parseInt(...)` per a enters).

---

## 🔁 El bucle for-each

```java
		// Atenció aquest bucle és un for-each. Cal llegir-lo com:
		// Per cada element que hi ha a l'array 'arrNotes', faràs una volta al bucle, i per cada volta assignaràs 
		// un dels valors de l'array a dins de la variable "nota". De manera que a cada volta que facis al bucle, la  
		// variable "nota" anirà agafant cada valor que toqui. La 1a volta => primer valor, 2a volta => 2n valor,...		
		// La variable 'nota' només té validesa dins del bucle. Un cop s'acaba, és eliminada.
		for(String nota: arrNotes) {
			// ==> El bucle comença amb el primer valor d'arrNotes i acaba automàticament quan arriba a l'últim valor.
			System.out.println("Aquí tens un " + nota);
		}
```

`for(String nota: arrNotes)` es llegeix: **"per a cada `nota` de `arrNotes`"**.

| Tros | Què és |
|------|--------|
| `String` | El tipus de cada element (l'array és `String[]`) |
| `nota` | Una variable que, a cada volta, **val un element diferent** |
| `:` | "de" / "dins de" |
| `arrNotes` | L'array que es recorre |

| Volta | `nota` val | Imprimeix |
|:-----:|:----------:|-----------|
| 1 | `"10"` | `Aquí tens un 10` |
| 2 | `"8.5"` | `Aquí tens un 8.5` |
| ... | ... | ... |
| 7 | `"7.5"` | `Aquí tens un 7.5` |

### `for` normal vs for-each

Aquests dos fan el mateix:

```java
for (int i = 0; i < arrNotes.length; i++) {
	System.out.println("Aquí tens un " + arrNotes[i]);
}
```

```java
for (String nota : arrNotes) {
	System.out.println("Aquí tens un " + nota);
}
```

| | `for` normal | for-each |
|---|---|---|
| Té comptador `i` | ✅ | ❌ |
| Saps en quina posició ets | ✅ | ❌ |
| Pots **escriure** a l'array (`array[i] = ...`) | ✅ | ❌ |
| Més curt per **llegir** | | ✅ |

> [!TIP]
> Fes servir el **for-each** quan només vulguis **llegir** tots els elements, i el `for` normal quan necessitis la **posició** o vulguis **modificar** l'array.

---

## ✅ Resum

- `text.split(SEPARADOR)` → `String[]` amb els trossos. L'array es crea amb la mida justa: no cal `new String[...]`.
- Els trossos són **Strings** (encara que semblin números).
- for-each: `for (TIPUS element : array) { ... }` → passa per tots els elements, sense índex.
