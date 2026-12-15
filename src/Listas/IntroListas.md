# IntroListas — L'`ArrayList`: un array que creix i s'encongeix

[🏠 Índex](../../README.md) · [📦 Paquet](README.md) · [⬅️ Anterior](../arrays/exemplesSplit.md) · [Següent ➡️](LlistesStrings.md)

Fitxer: `src/Listas/IntroListas.java`

> [!NOTE]
> Convé tenir clar què és un array: [IntroArrays](../arrays/IntroArrays.md). Aquí es compara tota l'estona llista ↔ array.

---

## El codi

```java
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
```

**Sortida per consola:**

```
0
[]
4
[4, 3, 2, 1]
5
[4, 3, 8, 2, 1]
2
[4, 3, 8, 789, 1]
4
[4, 8, 789, 1]
```

---

## 🤔 Array vs llista

L'array té un problema: **la mida és fixa**. Si el crees amb 10 caselles i en necessites 11, no pots. I si en vols treure una, tampoc.

La **llista** (`ArrayList`) és com un array que **creix i s'encongeix** sol:

| | Array (`int[]`) | Llista (`ArrayList<Integer>`) |
|---|---|---|
| Mida | **Fixa**, es decideix en crear-lo | **Variable**: comença buida i creix |
| Afegir / treure caselles | ❌ No es pot | ✅ `add` / `remove` |
| Llegir posició 3 | `array[3]` | `lista.get(3)` |
| Escriure a la posició 3 | `array[3] = x;` | `lista.set(3, x);` |
| Quants elements té | `array.length` | `lista.size()` |
| Imprimir-lo | ❌ surt `[I@4517d9a3` | ✅ surt `[4, 3, 2, 1]` |

---

## 1️⃣ Crear una llista

```java
		//inicializacion
		//ArrayList<TIPO> nombre = new ArrayList<>();
		//TIPO es el tipo de la lista. Tiene que ser una clase, no puede ser int, debe ser Integer
		
		ArrayList<Integer> lista = new ArrayList<>();
```

| Tros | Què vol dir |
|------|-------------|
| `import java.util.ArrayList;` | Com l'`Scanner`, cal importar-la (a dalt de tot) |
| `ArrayList<Integer>` | El tipus: "llista d'`Integer`". El tipus dels elements va entre `< >` |
| `new ArrayList<>()` | Crea una llista **buida**. Els `<>` buits: Java ja sap el tipus per l'esquerra |

### `Integer` i no `int`

Entre `< >` **no** es poden posar `int`, `double`, `boolean`... (els tipus "simples", en minúscula). Cal fer servir la seva **versió amb majúscula** (una *classe*):

| Tipus simple | Per a llistes |
|--------------|---------------|
| `int` | `Integer` |
| `double` | `Double` |
| `boolean` | `Boolean` |
| `char` | `Character` (com a [novaContrasenya](../operacionsStrings/novaContrasenya.md)) |
| `String` | `String` (ja és una classe) |

> [!NOTE]
> A la pràctica, un `Integer` es fa servir com un `int`: `lista.add(4)` i `int a = lista.get(3);` funcionen sense haver de convertir res. Java ho fa sol.

## 2️⃣ `size()` i imprimir

```java
		//en las listas size seria el length. No se llama length, se llama size. No me pregunteis por que
		System.out.println(lista.size());
		
		//la lista al contrario que el array se puede imprimir directamente
		System.out.println(lista);
```

- Una llista nova està **buida**: `size()` → `0`, i s'imprimeix com `[]`.
- **Sí** que es pot imprimir directament: surt entre claudàtors i separada per comes.

> [!TIP]
> Recapitulant com es diu "quants n'hi ha" a cada lloc:
>
> | String | Array | Llista |
> |--------|-------|--------|
> | `text.length()` | `array.length` | `lista.size()` |

---

## 3️⃣ `add`: afegir

```java
		//ADD EL ADD POR DEFECTO AÑADE EN LA POSICION FINAL DE LA LISTA
		lista.add(4);
		lista.add(3);
		lista.add(2);
		lista.add(1);
		System.out.println(lista.size());
		System.out.println(lista);
```

`lista.add(VALOR)` → posa el valor **al final**. La llista creix:

```
   []  →  [4]  →  [4, 3]  →  [4, 3, 2]  →  [4, 3, 2, 1]        size = 4
```

### `add` en una posició concreta

```java
		//pero no tiene por que
		//al add le puedes decir que te lo ponga en una posicion en concreto
		lista.add(2, 8);
```

`lista.add(POSICIÓ, VALOR)` → **insereix** el valor a aquella posició, i **empeny cap a la dreta** tot el que hi havia a partir d'allà.

```
   posició:     0    1    2    3
   abans:     [ 4,   3,   2,   1 ]
                          ▲
                     add(2, 8)
   posició:     0    1    2    3    4
   després:   [ 4,   3,   8,   2,   1 ]        size = 5
                          ↑    └──┴── s'han desplaçat
```

> [!IMPORTANT]
> L'ordre dels paràmetres és **primer la posició, després el valor**: `add(2, 8)` vol dir "a la posició 2, posa-hi un 8".

---

## 4️⃣ `get`: llegir

```java
		//GET EL GET ES PARA LEER DE UNA LISTA
		int a = lista.get(3); //int a = array[3];
		System.out.println(a);
```

`lista.get(3)` → el valor de la posició 3. Amb `[4, 3, 8, 2, 1]` → **`2`**. Equival a `array[3]`.

## 5️⃣ `set`: escriure (substituir)

```java
		//SET EL SET ES PARA ESCRIBIR EN UNA LISTA
		int num = 789;
		lista.set(3, num); //ponme en la posicion 3, el numero
		//array[3] = num;
		System.out.println(lista);
```

`lista.set(3, num)` → **substitueix** el valor de la posició 3. **No** n'afegeix cap: la mida no canvia.

```
   abans:     [ 4,   3,   8,   2,   1 ]
                              ▲
   després:   [ 4,   3,   8, 789,   1 ]        size = 5 (igual)
```

> [!WARNING]
> **`add(pos, valor)` vs `set(pos, valor)`**: s'escriuen igual però fan coses diferents!
> - `add(3, 789)` → **insereix**: `[4, 3, 8, 789, 2, 1]` (6 elements)
> - `set(3, 789)` → **substitueix**: `[4, 3, 8, 789, 1]` (5 elements, el `2` desapareix)

## 6️⃣ `remove`: eliminar

```java
		//REMOVE elimina una posicion de la lista
		
		lista.remove(1);
		System.out.println(lista.size());
		System.out.println(lista);
```

`lista.remove(1)` → elimina l'element de la **posició 1**, i tot el que hi ha a la dreta **es desplaça cap a l'esquerra**.

```
   posició:     0    1    2    3    4
   abans:     [ 4,   3,   8, 789,   1 ]
                     ✗
   posició:     0    1    2    3
   després:   [ 4,   8, 789,   1 ]             size = 4
```

> [!WARNING]
> **Compte amb les llistes d'`Integer`!** `lista.remove(1)` treu la **posició 1** (el `3`), **no** el número `1`. Si volguessis treure el **valor** 1, hauries d'escriure `lista.remove(Integer.valueOf(1))`. Amb les llistes de `String` no hi ha aquest problema ([LlistesStrings](LlistesStrings.md)).

---

## 📋 Resum dels mètodes

```java
		//METODOS QUE MODIFICAN EL TAMAÑO DE LA LISTA (Y POR TANTO NO TIENEN EQUIVALENCIA CON EL ARRAY)
		//ADD(VALOR)
		//ADD(POSICION, VALOR)
		//REMOVE(POSICION)
		//REMOVE(VALOR)
		
		
		//METODOS QUE NO MODIFICAN EL TAMAÑO DE LA LISTA (Y POR TANTO TIENEN EQUIVALENCIA CON ARRAYS)
		//GET(POSICION)  =>   a = array[POSICION]
		//SET(POSICION, VALOR) =>  array[POSICION] = VALOR;  
```

| Mètode | Què fa | Canvia la mida? | Amb arrays |
|--------|--------|:---------------:|------------|
| `add(valor)` | Afegeix al final | ✅ +1 | ❌ no es pot |
| `add(posició, valor)` | Insereix a la posició | ✅ +1 | ❌ no es pot |
| `remove(posició)` | Treu el de la posició | ✅ -1 | ❌ no es pot |
| `remove(valor)` | Treu el primer amb aquest valor | ✅ -1 | ❌ no es pot |
| `get(posició)` | Llegeix | ❌ | `a = array[posició]` |
| `set(posició, valor)` | Substitueix | ❌ | `array[posició] = valor;` |
| `size()` | Quants elements | ❌ | `array.length` |

### Traça de tot el programa

| Línia | `lista` | `size()` |
|-------|---------|:--------:|
| `new ArrayList<>()` | `[]` | 0 |
| `add(4)` `add(3)` `add(2)` `add(1)` | `[4, 3, 2, 1]` | 4 |
| `add(2, 8)` | `[4, 3, 8, 2, 1]` | 5 |
| `get(3)` | *(no canvia; dona `2`)* | 5 |
| `set(3, 789)` | `[4, 3, 8, 789, 1]` | 5 |
| `remove(1)` | `[4, 8, 789, 1]` | 4 |

---

## ✅ Resum

- `ArrayList<Integer> lista = new ArrayList<>();` → llista buida d'enters (`Integer`, no `int`).
- Creix amb `add` i s'encongeix amb `remove`. Les posicions comencen a 0, com als arrays.
- `get` = llegir, `set` = substituir. `add(pos, v)` **insereix**, `set(pos, v)` **substitueix**.
- `size()` en comptes de `length`. Es pot imprimir directament.
