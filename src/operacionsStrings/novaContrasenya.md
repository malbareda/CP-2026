# novaContrasenya — Operacions amb Strings: validar una contrasenya

[🏠 Índex](../../README.md) · [📦 Paquet](README.md) · [⬅️ Anterior](../buclesAcumulador/ElAcumulador.md) · [Següent ➡️](../arrays/IntroArrays.md)

Fitxer: `src/operacionsStrings/novaContrasenya.java`

> [!TIP]
> Al mateix paquet hi ha [metodes_strings_java.md](metodes_strings_java.md), una llista dels mètodes de `String` més útils. Aquest apunt explica els que fa servir aquest programa.

---

## 🎯 Què ha de fer

```java
		/*
		 *  Crea un programa que et demana que escriguis una contrasenya i et valida si compleix
		 *  amb tots els requisits necessaris de seguretat. Per exemple:
		 *  - que tingui una longitud mínim de 8 caràcters
		 *  - que tingui almenys un caràcter en minúscules 
		 *  - que tingui almenys un caràcter en majúscules
		 *  - que tingui almenys un dígit numèric
		 *  - que NO tingui espais en blanc, ni al principi ni al final
		 *  - que sigui DIFERENT a la contrassenya actual
		 *  
		 *  Per fer tot això necessitem fer OPERACIONS AMB STRINGS. 
		 *  
		 */
```

---

## El codi

```java
package operacionsStrings;

import java.util.Scanner;

public class novaContrasenya {

	public static void main(String[] args) {
		/*
		 *  Crea un programa que et demana que escriguis una contrasenya i et valida si compleix
		 *  amb tots els requisits necessaris de seguretat. Per exemple:
		 *  - que tingui una longitud mínim de 8 caràcters
		 *  - que tingui almenys un caràcter en minúscules 
		 *  - que tingui almenys un caràcter en majúscules
		 *  - que tingui almenys un dígit numèric
		 *  - que NO tingui espais en blanc, ni al principi ni al final
		 *  - que sigui DIFERENT a la contrassenya actual
		 *  
		 *  Per fer tot això necessitem fer OPERACIONS AMB STRINGS. 
		 *  
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Escriu la contrasenya actual: ");
		String actual = sc.nextLine();  // Sabadell123
		
		System.out.println("Escriu la nova contrasenya: ");
		String nova = sc.nextLine();	// sabadell123
				
		//  if actual == nova    <=== ERRROR! NO PUC COMPARAR STRINGS AMB L'OPERADOR ==
		/*
		 * Comprovem que la 'nova' contrasenya sigui diferent a 'l'actual'
		 */
		if (actual.equals(nova)) {
			System.out.println("Error, has de posar una contrasenya diferent");
			
		} else {
			
			System.out.println("Contrasenyes diferents, seguim amb la validació");
			
			/*
			 * Comprovem que la longitud de la nova constrasenya sigui d'almenys 8 caràcters
			 */
			if (nova.length() < 8) {
				System.out.println("Contrasenya massa curta");
				
			} else {
				
				System.out.println("Longitud vàlida. Seguim...");
				
				/*
				 * Comprovem que no hi hagi espais en blanc al principi ni al final
				 */
				if( nova.length() != nova.strip().length() ) {
					System.out.println("Error, hi ha espais en blanc");
					
				} else {
					
					System.out.println("Sense espais. Seguim");
					
					/*
					 * Comprovem que hi hagi almenys 1 majúscula, 1 minúscula i un caràcter numèric
					 * Fem un bucle i revisem, caràcter a caràcter
					 * Crearem 3 variables booleanes que canviaran a True dins del bucle quan trobin 
					 * els valors que representen
					 */
					
					boolean maj=false , min=false , num=false;
					int llarg = nova.length();
					
					for (int i=0; i<llarg; i++) {
						// Ara mirarem, posició per posició, cada caràcter per veure si compleix alguna condició
						
						Character lletra = nova.charAt(i);
												
						if (Character.isUpperCase(lletra))	{	
							maj = true;		
						}
						if (Character.isLowerCase(lletra))	{	
							min = true;		
						}
						if (Character.isDigit(lletra))	{	
							num = true;		
						}
							
					}
					if (maj == true && min == true && num == true) {
						System.out.println("Tot correcte. Contrasenya canviada.");
					}					
					else {
						System.out.println("Error, et falta una majúscula, o una minúscula o un dígit");
					}
				}
			}
		}
		
		sc.close();
	}
}
```

**Exemples d'execució** (primer la contrasenya actual, després la nova):

| Actual | Nova | Última línia que surt |
|--------|------|-----------------------|
| `Sabadell123` | `Sabadell123` | `Error, has de posar una contrasenya diferent` |
| `a` | `Ab1` | `Contrasenya massa curta` |
| `a` | ` Sabadell123` *(amb un espai davant)* | `Error, hi ha espais en blanc` |
| `Sabadell123` | `sabadell123` | `Error, et falta una majúscula, o una minúscula o un dígit` |
| `sabadell123` | `Sabadell123` | `Tot correcte. Contrasenya canviada.` |

---

## 🪜 L'estructura: `if` dins d'`else` dins d'`else`...

Cada comprovació només es fa si l'anterior ha anat bé. Per això cada `if` nou va **dins de l'`else`** de l'anterior. A la primera que falla, s'imprimeix l'error i **ja no es mira res més**.

```mermaid
flowchart TD
    A{"actual.equals(nova)?"} -- "✅ iguals" --> E1["Error, has de posar una<br/>contrasenya diferent"]
    A -- "❌ diferents" --> B{"nova.length() < 8 ?"}
    B -- "✅" --> E2["Contrasenya massa curta"]
    B -- "❌" --> C{"length != strip().length ?"}
    C -- "✅" --> E3["Error, hi ha espais en blanc"]
    C -- "❌" --> D["for: mirar cada caràcter<br/>maj / min / num"]
    D --> F{"maj && min && num ?"}
    F -- "✅" --> OK["Tot correcte.<br/>Contrasenya canviada."]
    F -- "❌" --> E4["Error, et falta una majúscula,<br/>o una minúscula o un dígit"]
```

> [!TIP]
> Com que hi ha tants nivells de claus `{ }`, és molt important **sagnar bé** (Eclipse: `Ctrl + Shift + F` ho formata sol). Així es veu quin `else` va amb quin `if`.

---

## 1️⃣ Comparar Strings: `.equals()`, mai `==`

```java
		//  if actual == nova    <=== ERRROR! NO PUC COMPARAR STRINGS AMB L'OPERADOR ==
		/*
		 * Comprovem que la 'nova' contrasenya sigui diferent a 'l'actual'
		 */
		if (actual.equals(nova)) {
```

| Amb `int` | Amb `String` |
|-----------|--------------|
| `a == b` ✅ | `actual == nova` ❌ |
| | `actual.equals(nova)` ✅ |

- `actual.equals(nova)` → `true` si tenen **exactament les mateixes lletres**.
- Distingeix **majúscules**: `"Sabadell123".equals("sabadell123")` → `false`. Per això, amb l'exemple dels comentaris (`Sabadell123` i `sabadell123`), el programa diu `Contrasenyes diferents`.

> [!WARNING]
> Amb Strings, `==` **compila** però no compara les lletres: mira si són **el mateix objecte a la memòria**. Dos textos iguals llegits del teclat són dos objectes diferents → `==` dona `false` encara que s'escriguin igual. **Sempre `.equals()`.**

> [!NOTE]
> Per això el `switch` amb text ([exempleString](../alternativesswitch/exempleString.md)) també distingeix majúscules: per dins fa servir `.equals()`.

---

## 2️⃣ La longitud: `.length()`

```java
			if (nova.length() < 8) {
```

`nova.length()` → **quants caràcters** té el text, comptant-ho tot (lletres, números, espais, símbols).

| Text | `.length()` |
|------|:-----------:|
| `"Ab1"` | 3 |
| `"Sabadell123"` | 11 |
| `" Sabadell123"` | 12 (l'espai també compta) |

> [!NOTE]
> Amb els Strings, `length()` porta **parèntesis** (és un mètode). Amb els arrays, `.length` va **sense** parèntesis ([IntroArrays](../arrays/IntroArrays.md)). I amb les llistes es diu `.size()` ([IntroListas](../Listas/IntroListas.md)).

---

## 3️⃣ Espais al principi o al final: `.strip()`

```java
				if( nova.length() != nova.strip().length() ) {
```

`nova.strip()` → una còpia del text **sense els espais del principi ni del final**.

El truc: si en treure els espais la longitud **canvia**, és que **n'hi havia**.

| `nova` | `nova.strip()` | `length` → `strip().length` | Espais? |
|--------|----------------|:---------------------------:|:-------:|
| `"Sabadell123"` | `"Sabadell123"` | 11 → 11 | ❌ cap |
| `" Sabadell123"` | `"Sabadell123"` | 12 → 11 | ✅ n'hi ha |
| `"Saba dell123"` | `"Saba dell123"` | 12 → 12 | ❌ (el del mig no compta) |

> [!NOTE]
> Tal com diu l'enunciat ("ni al principi ni al final"), un espai **al mig** (`Saba dell123`) **sí que s'accepta**: `strip()` només treu els dels extrems.

> [!NOTE]
> `strip()` **no canvia** `nova`: en crea una còpia nova. Els Strings de Java no es poden modificar (són *immutables*; ho diu [metodes_strings_java.md](metodes_strings_java.md)).

---

## 4️⃣ Recórrer el text lletra a lletra: `.charAt(i)`

```java
					boolean maj=false , min=false , num=false;
					int llarg = nova.length();
					
					for (int i=0; i<llarg; i++) {
						// Ara mirarem, posició per posició, cada caràcter per veure si compleix alguna condició
						
						Character lletra = nova.charAt(i);
```

Un String és una fila de caràcters, i **cada un té una posició** que comença per **0**:

```
   nova = "Sabadell123"

   posició:   0   1   2   3   4   5   6   7   8   9   10
            ┌───┬───┬───┬───┬───┬───┬───┬───┬───┬───┬───┐
   caràcter:│ S │ a │ b │ a │ d │ e │ l │ l │ 1 │ 2 │ 3 │
            └───┴───┴───┴───┴───┴───┴───┴───┴───┴───┴───┘
   length() = 11  →  posicions de 0 a 10
```

- `nova.charAt(i)` → el caràcter que hi ha a la posició `i`.
- El `for` de `0` a `llarg` (sense incloure'l) passa per **totes** les posicions. És el `for(int i=0; i<N; i++)` de [introduccioFor](../introbucles/introduccioFor.md).

> [!NOTE]
> `boolean maj=false , min=false , num=false;` declara **tres variables del mateix tipus en una línia**, separades per comes. És el mateix que fer-ne tres línies.

> [!NOTE]
> `Character` és el tipus d'un **caràcter** (una sola lletra). També existeix `char` (en minúscula), que és el mateix però "simple". Aquí funcionen tots dos igual.

---

## 5️⃣ Les tres "banderes" booleanes

```java
						if (Character.isUpperCase(lletra))	{	
							maj = true;		
						}
						if (Character.isLowerCase(lletra))	{	
							min = true;		
						}
						if (Character.isDigit(lletra))	{	
							num = true;		
						}
```

| Mètode | Pregunta | `'S'` | `'a'` | `'1'` |
|--------|----------|:-----:|:-----:|:-----:|
| `Character.isUpperCase(lletra)` | És **majúscula**? | ✅ | ❌ | ❌ |
| `Character.isLowerCase(lletra)` | És **minúscula**? | ❌ | ✅ | ❌ |
| `Character.isDigit(lletra)` | És un **dígit** (0-9)? | ❌ | ❌ | ✅ |

La idea de les **banderes**: comencen a `false` ("encara no n'he trobat cap"). Quan es troba **una sola** lletra que compleix, la bandera passa a `true` i **ja no torna mai a `false`**.

> [!IMPORTANT]
> Són **tres `if` separats**, no `else if`: una mateixa lletra s'ha de poder comprovar per a les tres coses. (Mira la diferència a [ElTeuAmicElseIf](../alternativesifs/ElTeuAmicElseIf.md).)

Traça amb `nova = "Sabadell123"`:

| `i` | `lletra` | `maj` | `min` | `num` |
|:---:|:--------:|:-----:|:-----:|:-----:|
| — | — | false | false | false |
| 0 | `S` | **true** | false | false |
| 1 | `a` | true | **true** | false |
| 2–7 | `b a d e l l` | true | true | false |
| 8 | `1` | true | true | **true** |
| 9–10 | `2 3` | true | true | true |

```java
					if (maj == true && min == true && num == true) {
```

Al final, si **les tres** són `true` → `Tot correcte`. Amb `sabadell123` (sense majúscula), `maj` es queda a `false` → error.

> [!TIP]
> Com que `maj` ja és un `boolean`, `maj == true` és el mateix que `maj`. Es podria escriure més curt: `if (maj && min && num)`.

> [!NOTE]
> El missatge d'error no diu **quina** falta (`et falta una majúscula, o una minúscula o un dígit`). Si es volgués concretar, es podria mirar cada bandera amb un `if` per separat.

---

## ✅ Resum

| Vull... | Mètode |
|---------|--------|
| Comparar dos textos | `a.equals(b)` (mai `==`) |
| Saber quants caràcters té | `text.length()` |
| Treure espais del principi i el final | `text.strip()` |
| Agafar el caràcter de la posició `i` | `text.charAt(i)` (comença a 0) |
| Saber si un caràcter és majúscula / minúscula / dígit | `Character.isUpperCase` / `isLowerCase` / `isDigit` |

- Per recórrer un text: `for (int i=0; i<text.length(); i++)` + `charAt(i)`.
- **Banderes**: un `boolean` que comença a `false` i passa a `true` quan es troba alguna cosa.
