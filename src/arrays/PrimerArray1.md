# PrimerArray1 — Exercici: omplir un array i consultar una posició

[🏠 Índex](../../README.md) · [📦 Paquet](README.md) · [⬅️ Anterior](IntroArrays.md) · [Següent ➡️](exemplesSplit.md)

Fitxer: `src/arrays/PrimerArray1.java`

> [!NOTE]
> Fa servir el que s'explica a [IntroArrays](IntroArrays.md): crear, omplir i recórrer un array.

---

## 🎯 Què ha de fer

L'entrada té aquest format:

1. Un número **`k`**: quants números vindran.
2. **`k` números**.
3. Un número **`n`**: una posició.

S'han d'escriure **tots** els números i, al final, **el de la posició `n`**.

---

## El codi

```java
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
```

**Exemple d'execució:**

```
4 10 20 30 40 2      ← jo escric això
10
20
30
40
30
```

---

## 🔍 Pas a pas

### 1. La mida ve del teclat

```java
		int k = sc.nextInt();
		
		int[] a = new int[k];
```

A [IntroArrays](IntroArrays.md) la mida era fixa (`new int[10]`). Aquí **la decideix l'usuari**: es llegeix `k` i es crea un array de `k` caselles.

> [!IMPORTANT]
> Primer s'ha de **llegir** `k` i **després** crear l'array. Un cop creat, la mida ja no es pot canviar.

Amb `k = 4`:

```
   posició:  0    1    2    3
           ┌────┬────┬────┬────┐
   a     → │ 0  │ 0  │ 0  │ 0  │
           └────┴────┴────┴────┘
```

### 2. Omplir-lo

```java
		//FOR DE OMPLIR L'ARRAY
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
		//FIN
```

Es llegeixen els `k` números i cadascun va a la seva casella:

| `i` | Llegeix | `a` després |
|:---:|:-------:|-------------|
| 0 | 10 | `[10, 0, 0, 0]` |
| 1 | 20 | `[10, 20, 0, 0]` |
| 2 | 30 | `[10, 20, 30, 0]` |
| 3 | 40 | `[10, 20, 30, 40]` |

> [!NOTE]
> `a.length` val el mateix que `k` (4). Es podria escriure `i < k`, però `a.length` és més segur: sempre és la mida real de l'array.

### 3. Llegir la posició i imprimir-ho tot

```java
		int n = sc.nextInt();
		
		//FOR DE IMPRIMIR L'ARRAY
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		
		System.out.println(a[n]);
```

- Es llegeix `n = 2`.
- El `for` imprimeix `10` `20` `30` `40`.
- `a[n]` → `a[2]` → **`30`**. La posició 2 és la **tercera** casella (es comença a comptar per 0).

> [!NOTE]
> Fixa't que `n` es llegeix **abans** d'imprimir, encara que només es faci servir al final. L'ordre de llegir ha de seguir l'ordre de l'**entrada**: primer `k`, després els números, després `n`.

---

## 💥 I si `n` no és una posició vàlida?

```
3 1 2 3 3            ← k=3, números 1 2 3, n=3
1
2
3
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
```

Amb `k = 3` les posicions són **0, 1 i 2**. La posició `3` no existeix → el programa peta a la línia `System.out.println(a[n]);`.

> [!TIP]
> Si l'enunciat digués que `n` pot ser incorrecta, es podria comprovar abans amb un `if`:
>
> ```java
> if (n >= 0 && n < a.length) {
> 	System.out.println(a[n]);
> }
> ```

---

## ✅ Resum

- Llegir la mida → `new int[k]` → `for` per omplir → `for` per imprimir.
- Les posicions van de `0` a `a.length - 1`.
- `a[n]` amb una `n` fora de rang → `ArrayIndexOutOfBoundsException`.
