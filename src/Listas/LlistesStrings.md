# LlistesStrings — Llistes de text: `remove` per valor i `contains`

[🏠 Índex](../../README.md) · [📦 Paquet](README.md) · [⬅️ Anterior](IntroListas.md) · [Següent ➡️](Dominados.md)

Fitxer: `src/Listas/LlistesStrings.java`

> [!NOTE]
> Els mètodes bàsics de les llistes (`add`, `get`, `set`, `remove`, `size`) estan explicats a [IntroListas](IntroListas.md).

---

## El codi

```java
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
```

**Sortida per consola:**

```
[Monitor Grande, Plata, Coche, Cafe, Niebla]
[Rapido, Monitor Grande, Plata, Coche, Cafe, Niebla]
[Monitor Grande, Coche, Cafe, Niebla]
[Plata, Monitor Grande, Coche, Cafe, Niebla, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata]
[Monitor Grande, Coche, Cafe, Niebla, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata, Plata]
false
[Monitor Grande, Coche, Cafe, Niebla]
false
```

---

## 1️⃣ Una llista de `String`

```java
		ArrayList<String> ls = new ArrayList<>();
		
		ls.add("Monitor Grande");
		ls.add("Plata");
		ls.add("Coche");
		ls.add("Cafe");
		ls.add("Niebla");
		
		System.out.println(ls);
```

Igual que la d'`Integer`, però amb `<String>`. Cada element és un text sencer, encara que tingui espais (`"Monitor Grande"` és **un sol** element).

```
   posició:        0           1        2       3        4
   ls  →  [ "Monitor Grande", "Plata", "Coche", "Cafe", "Niebla" ]      size = 5
```

> [!NOTE]
> En imprimir la llista, els textos surten **sense cometes**: `[Monitor Grande, Plata, ...]`.

```java
		ls.add(0,"Rapido");
```

`add(0, ...)` → insereix **al principi**, i tots els altres es desplacen una posició:

```
   [ "Rapido", "Monitor Grande", "Plata", "Coche", "Cafe", "Niebla" ]    size = 6
```

---

## 2️⃣ `remove` per posició i per valor

```java
		//remove cuando tienes valores
		
		//cuando tengo valores peudo borrar por indice...
		ls.remove(0);
		//pero tambien por valor
		ls.remove("Plata");
		System.out.println(ls);
```

| Crida | Què li passo | Què treu |
|-------|--------------|----------|
| `ls.remove(0)` | un **número** → una **posició** | el de la posició 0 (`"Rapido"`) |
| `ls.remove("Plata")` | un **text** → un **valor** | l'element que sigui igual a `"Plata"` |

Java sap quin dels dos vols pel **tipus** del que li passes. Resultat: `[Monitor Grande, Coche, Cafe, Niebla]`.

> [!NOTE]
> En una llista de `String` no hi ha confusió possible. En una llista d'`Integer`, en canvi, `remove(1)` sempre és **posició** (mira l'avís de [IntroListas](IntroListas.md)).

> [!NOTE]
> Per saber si un element és igual a `"Plata"`, `remove` fa servir `.equals()` per dins ([novaContrasenya](../operacionsStrings/novaContrasenya.md)): distingeix majúscules (`"plata"` no el trobaria).

---

## 3️⃣ `remove` per valor només treu el **primer**

```java
		ls.add(0,"Plata");
		ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");ls.add("Plata");
		System.out.println(ls);
```

S'afegeix un `"Plata"` al **principi** i **15** més al **final**. (Diverses instruccions en una sola línia: es pot fer, perquè cada una acaba en `;`, però costa més de llegir.)

```java
		ls.remove("Plata");//el remove solo borra la primera que se encuentra
		System.out.println(ls);
```

`remove("Plata")` busca d'esquerra a dreta, treu **el primer** que troba i **s'atura**. Els altres 15 es queden.

```
   abans:   [Plata, Monitor Grande, Coche, Cafe, Niebla, Plata, Plata, ... ]
              ✗
   després: [Monitor Grande, Coche, Cafe, Niebla, Plata, Plata, ... ]     (15 "Plata")
```

---

## 4️⃣ `remove` retorna un `boolean`

```java
		//el metodo remove devuelve un booleano si se ha borrado o no
		
		boolean a = ls.remove("Platano");
		System.out.println(a);
```

`remove(valor)` no només esborra: també **respon** si ho ha pogut fer.

| Resultat | Vol dir |
|:--------:|---------|
| `true` | L'ha trobat i l'ha esborrat |
| `false` | No l'ha trobat: la llista no canvia |

`"Platano"` no hi és → **`false`**.

> [!NOTE]
> Abans, a `ls.remove("Plata");`, també retornava un `boolean`, però no el guardàvem enlloc. Java ho permet: si no et cal la resposta, la pots ignorar.

---

## 5️⃣ Esborrar TOTS els "Plata": `while(ls.remove("Plata"));`

```java
		//si quisieramos borrar TODOS los Plata de una lista como lo hariamos?
		while(ls.remove("Plata")); //jodidamente elegante
		System.out.println(ls); //me quedé sin plata. Marc López - 2026
```

Aquesta línia és curta però té molta feina. Per entendre-la:

1. La **condició** del `while` és `ls.remove("Plata")`.
2. Per **comprovar** la condició, Java ha d'**executar** el `remove`: esborra un `"Plata"` i retorna `true`.
3. `true` → fa una volta. Però el bucle **no té cos**: el `;` just després del `)` és un bloc **buit**. No fa res i torna a la condició.
4. Torna a cridar `remove`: esborra un altre `"Plata"` → `true`...
5. Quan ja no en queda cap, `remove` retorna **`false`** → **surt**.

| Volta | `ls.remove("Plata")` | "Plata" que queden |
|:-----:|:--------------------:|:------------------:|
| 1 | esborra un → `true` | 14 |
| 2 | esborra un → `true` | 13 |
| ... | ... | ... |
| 15 | esborra l'últim → `true` | 0 |
| 16 | no en troba → `false` | 0 → **surt** |

Resultat: `[Monitor Grande, Coche, Cafe, Niebla]`.

És la mateixa idea que el bucle per verificar ([IntroduccioWhile](../introbucles/IntroduccioWhile.md)): **la condició canvia sola**, perquè cada vegada que es mira esborra un element.

Escrit de la manera "llarga", seria:

```java
boolean esborrat = ls.remove("Plata");
while (esborrat) {
	esborrat = ls.remove("Plata");
}
```

> [!WARNING]
> Normalment, un `;` just després del `while(...)` o del `for(...)` és un **error** (el bucle queda buit sense voler). Aquí és **a propòsit**: tota la feina es fa dins de la condició. Si no ho tens clar, millor escriu la versió llarga.

---

## 6️⃣ `contains`: hi és o no?

```java
		//CONTAINS
		
		System.out.println(ls.contains("Dia Soleado"));
```

`ls.contains(valor)` → **`true`** si l'element és a la llista, **`false`** si no. **No canvia** la llista.

`"Dia Soleado"` no hi és → **`false`**.

> [!TIP]
> Molt útil dins d'un `if`: `if (ls.contains("Cafe")) { ... }`.

---

## ✅ Resum

| Mètode | Què fa | Retorna |
|--------|--------|---------|
| `remove(posició)` | Treu el de la posició | l'element esborrat |
| `remove(valor)` | Treu **el primer** igual al valor | `true` si l'ha esborrat, `false` si no l'ha trobat |
| `contains(valor)` | Mira si hi és | `true` / `false` |

- Per esborrar **tots** els que són iguals: `while(ls.remove("Plata"));`
- La comparació de textos distingeix majúscules (fa servir `.equals()`).
