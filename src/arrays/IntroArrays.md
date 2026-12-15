# IntroArrays — Què és un array: crear, escriure, llegir i recórrer

[🏠 Índex](../../README.md) · [📦 Paquet](README.md) · [⬅️ Anterior](../operacionsStrings/novaContrasenya.md) · [Següent ➡️](PrimerArray1.md)

Fitxer: `src/arrays/IntroArrays.java`

---

## El codi

```java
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
```

**Exemple d'execució** (al final escric els números del `11` al `20`):

```
[I@4517d9a3
7
-----------
7
0
0
0
0
0
1234
0
0
0
-------------
3            ← aquests 10 números són aleatoris:
6               surten diferents cada vegada
...
9
--------------
11           ← els que he escrit jo
12
...
20
```

---

## 🤔 Per a què serveix

Fins ara, cada variable guardava **un sol valor**. Si volgués guardar les notes de 30 alumnes, necessitaria 30 variables: `nota1`, `nota2`, ..., `nota30`. 😩

Un **array** és **una sola variable amb moltes caselles**, numerades. Com una filera de taquilles:

```
   int[] array = new int[10];

   posició (índex):  0    1    2    3    4    5    6    7    8    9
                   ┌────┬────┬────┬────┬────┬────┬────┬────┬────┬────┐
   array         → │ 0  │ 0  │ 0  │ 0  │ 0  │ 0  │ 0  │ 0  │ 0  │ 0  │
                   └────┴────┴────┴────┴────┴────┴────┴────┴────┴────┘
                   array.length = 10
```

- Totes les caselles són del **mateix tipus** (aquí, `int`).
- Cada casella té un **índex** (posició) que **comença a 0**.
- La **mida** es decideix en crear-lo i **no es pot canviar** després.

---

## 1️⃣ Declarar (crear) un array

```java
		// Declaracio Arrays
		// tipus[] nomVariable = new tipus[MIDA]
		int[] array = new int[10];
```

| Tros | Què vol dir |
|------|-------------|
| `int[]` | El **tipus**: "array d'`int`". Els `[]` volen dir "array de". |
| `array` | El **nom** de la variable (es podria dir com volguéssim). |
| `new int[10]` | **Crea** un array nou amb **10 caselles** d'`int`. |

> [!NOTE]
> En crear-lo, totes les caselles valen **`0`** (és el valor per defecte dels `int`). Per això al recórrer-lo surten tants zeros.

## 2️⃣ Imprimir l'array directament: `[I@4517d9a3`

```java
		System.out.println(array);
```

Això **no** imprimeix els números! Surt una cosa rara com `[I@4517d9a3`:
- `[I` = "array d'`int`".
- `@4517d9a3` = una mena d'"adreça" a la memòria (cada execució surt diferent).

> [!WARNING]
> Per veure el contingut d'un array cal **recórrer-lo amb un `for`** (punt 5). Les **llistes**, en canvi, sí que es poden imprimir directament ([IntroListas](../Listas/IntroListas.md)).

## 3️⃣ Escriure en una casella

```java
		// ESCRIBIR
		array[0] = 7;
		array[6] = 1234;
```

`array[POSICIÓ] = VALOR;` → guarda el valor a la casella d'aquella posició.

```
   posició:  0     1    2    3    4    5    6     7    8    9
           ┌─────┬────┬────┬────┬────┬────┬──────┬────┬────┬────┐
   array → │  7  │ 0  │ 0  │ 0  │ 0  │ 0  │ 1234 │ 0  │ 0  │ 0  │
           └─────┴────┴────┴────┴────┴────┴──────┴────┴────┴────┘
```

## 💥 "Peta": posicions que no existeixen

```java
		// peta
		// array[10] = -35;
		// array[-1] = -35;
```

L'array té 10 caselles: de la **0 a la 9**. La posició `10` **no existeix** (seria l'onzena), ni tampoc la `-1`.

Si es descomentessin, el programa s'aturaria amb l'error:

```
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
```

> [!WARNING]
> **L'últim índex sempre és `length - 1`.** És l'error més típic amb arrays.

## 4️⃣ Llegir una casella

```java
		// LEER
		System.out.println(array[0]);
```

`array[0]` → el valor que hi ha a la posició 0 → `7`. Es pot imprimir, guardar en una variable (`int x = array[0];`), fer-hi operacions...

---

## 5️⃣ Recórrer l'array sencer

```java
		// LLEGIR L'ARRAY SENCER
		// RECORRER
		// for dels arrays, el 99.9% seran aixi (o al reves)
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}
```

**Recórrer** = passar per **totes** les caselles, una a una. Aquest `for` és **el patró més important dels arrays**:

| Peça | Per què |
|------|---------|
| `int i = 0` | La primera posició és la 0 |
| `i < array.length` | L'última és `length - 1`: amb `<` (no `<=`) no ens passem mai |
| `i++` | D'una en una |
| `array[i]` | A cada volta, la `i` és la posició que toca |

- `array.length` → quantes caselles té (10). **Sense parèntesis** (amb Strings era `.length()`).
- "(o al reves)" → per recórrer-lo de l'última a la primera: `for (int i = array.length - 1; i >= 0; i--)`.

> [!TIP]
> Fes servir **sempre `array.length`** en lloc d'escriure `10`. Si un dia canvies la mida, el `for` continua funcionant sol.

> [!TIP]
> A Eclipse, escriu `for` + `Ctrl + Espai` i tria *"iterate over array"*: t'escriu aquest `for` sencer.

---

## 6️⃣ Omplir l'array sencer: amb `Random`

```java
		// ESCRIURE L'ARRAY SENCER

		System.out.println("-------------");
		// Valors Randoms
		Random r = new Random();
		for (int i = 0; i < array.length; i++) { // Copypaste value!
			array[i] = r.nextInt(0, 10);// genera'm un numero aleatori entre 0 i 10 (10 no compta)
		}
```

- El **mateix `for`** de recórrer, però ara **escrivint** a cada casella (`array[i] = ...`) en comptes de llegir.
- "Copypaste value!": aquest `for` es fa servir tant que val la pena copiar-lo i enganxar-lo.
- `r.nextInt(0, 10)` → aleatori del **0 al 9** (el 10 no compta). Mira `Random` a [ElAcumulador](../buclesAcumulador/ElAcumulador.md).

```java
		// tornem a llegir per veure que s'ha escrit be
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}
```

I després es torna a recórrer per **comprovar** què s'ha guardat.

## 7️⃣ Omplir l'array sencer: amb el teclat

```java
		Scanner sc = new Scanner(System.in);
		// Valors de Teclat
		for (int i = 0; i < array.length; i++) {
			array[i] = sc.nextInt();
		}
```

Igual, però cada casella es llegeix del teclat: el programa espera **10 números**. Els valors aleatoris d'abans **es perden**: cada casella es **sobreescriu** amb el número nou.

---

## ✅ Resum

| Vull... | Codi |
|---------|------|
| Crear un array de 10 enters | `int[] array = new int[10];` |
| Escriure a la posició 3 | `array[3] = 7;` |
| Llegir la posició 3 | `array[3]` |
| Saber quantes caselles té | `array.length` (sense parèntesis) |
| Recórrer-lo (llegir o escriure) | `for (int i = 0; i < array.length; i++) { ... array[i] ... }` |

- Les posicions van de **0** a **`length - 1`**. Fora d'aquí → `ArrayIndexOutOfBoundsException`.
- En crear-lo, tot val `0`.
- `println(array)` no mostra els valors: s'ha de recórrer.
