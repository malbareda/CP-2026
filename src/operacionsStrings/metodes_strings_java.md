# Mètodes de Strings més útils en Java

*(Important! A Java els `String` són immutables, és a dir, aquests mètodes no modifiquen el text original, sinó que en creen un de nou).*

---

## 1- Els mètodes més habituals (imprescindibles)
Són els que faràs servir en gairebé cada programa per llegir, netejar i comparar dades.

* **Longitud (`length()`):** Retorna quants caràcters té el text (és un mètode, així que porta parèntesis).
  ```java
  String nom = "Anna";
  int lletres = nom.length(); // Retorna 4
  ```
* **Comparar textos (`equals()` / `equalsIgnoreCase()`):** **Molt important a Java!** Mai facis servir `==` per comparar textos; fes servir sempre aquests mètodes. El segon ignora majúscules i minúscules.
  ```java
  String a = "Hola";
  boolean diferents = a.equals("hola"); // Retorna false
  boolean iguals = a.equalsIgnoreCase("hola"); // Retorna true
  ```
* **Canviar majúscules i minúscules (`toUpperCase()` / `toLowerCase()`):** Transforma tot el text.
  ```java
  String crit = "hola".toUpperCase(); // Retorna "HOLA"
  String fluix = "HOla".toLowerCase(); // Retorna "hola"
  ```
* **Eliminar espais sobrants (`trim()` / `strip()`):** Esborra els espais en blanc de l'inici i del final. (`strip()` és la versió més moderna i recomanada des de Java 11).
  ```java
  String net = "  usuari@correu.com  ".strip(); // Retorna "usuari@correu.com"
  ```
* **Comprovar si conté un text (`contains()`):** Retorna `true` o `false` si troba la seqüència de lletres.
  ```java
  boolean teArrova = "hola@mon.cat".contains("@"); // Retorna true
  ```

---

## 2- Transformació i extracció (Manipulació activa)
Per tallar, unir, substituir o agafar parts concretes d'una cadena de text.

* **Agafar un sol caràcter (`charAt()`):** A Java no pots fer `text[0]` com en altres llenguatges; has de fer servir aquest mètode.
  ```java
  char primeraLletra = "Java".charAt(0); // Retorna 'J'
  ```
* **Unir una llista (`String.join()`):** És un mètode estàtic de la classe `String` que ajunta elements amb un separador.
  ```java
  String frase = String.join(" - ", "Un", "Dos", "Tres"); // Retorna "Un - Dos - Tres"
  ```
* **Substituir text (`replace()` / `replaceAll()`):** Canvia un caràcter o paraula per un altre.
  ```java
  String censurat = "Ets un tonto".replace("tonto", "*****"); // Retorna "Ets un *****"
  ```
* **Extreure un fragment (`substring()`):** Retalla des d'una posició d'inici fins a una de final (aquesta última no inclosa).
  ```java
  String tros = "Programació".substring(0, 4); // Retorna "Prog"
  ```
* **Dividir el text (`split()`):** Talla el text segons un separador i el guarda dins d'un *array* (`String[]`).
  ```java
  String[] fruites = "poma,pera,plàtan".split(","); // Crea un array de 3 elements
  ```

---

## 3- Cerca i comprovació precisa
Ideals per validar formats d'entrada, fitxers o comprovar si un text està buit.

* **Comprovar si està buit (`isEmpty()` / `isBlank()`):** `isEmpty()` mira si la longitud és 0. `isBlank()` (Java 11+) mira si és 0 o si només té espais en blanc (molt útil per a formularis).
  ```java
  boolean buit = "   ".isBlank(); // Retorna true
  ```
* **Trobar la posició (`indexOf()`):** Retorna la posició numèrica de la primera coincidència, o `-1` si no existeix.
  ```java
  int posicio = "elefant".indexOf("f"); // Retorna 3
  ```
* **Comprovar l'inici o el final (`startsWith()` / `endsWith()`):** Perfecte per validar extensions d'arxius o prefixos.
  ```java
  boolean esPdf = "document.pdf".endsWith(".pdf"); // Retorna true
  ```
* **Repetir text (`repeat()`):** Duplica el text les vegades que li demanis (Java 11+).
  ```java
  String linia = "-".repeat(10); // Retorna "----------"
  ```

---

## 4- Formatació i manipulació avançada (Menys habituals)
Aquests mètodes s'utilitzen per formatar sortides de dades complexes, treballar amb memòria a baix nivell o validar patrons estrictes.

* **Formatar cadenes (`String.format()` / `formatted()`):** Permet inserir variables dins d'un text amb un format específic (com limitar els decimals o afegir zeros a l'esquerra).
  ```java
  String preu = String.format("Total: %.2f €", 19.5); // Retorna "Total: 19,50 €"
  String hora = "%02d:%02d".formatted(9, 5); // Retorna "09:05" (Java 15+)
  ```
* **Validar amb expressions regulars (`matches()`):** Comprova si tot el text compleix un patró matemàtic (Regex), com ara tenir exactament 8 números i una lletra per a un DNI.
  ```java
  boolean sonNumeros = "12345".matches("\\d+"); // Retorna true
  ```
* **Convertir a *array* de caràcters (`toCharArray()`):** Transforma l'`String` en un `char[]` per poder-lo recórrer fàcilment amb un bucle `for-each`.
  ```java
  char[] lletres = "Hola".toCharArray(); // ['H', 'o', 'l', 'a']
  ```
* **Estandarditzar accents (`Normalizer.normalize()`):** A Java no està dins de `String`, sinó a `java.text.Normalizer`. Serveix per separar les lletres dels seus accents (per exemple, convertir `"à"` en `"a"` + `` "`" ``), molt útil per fer cercadors que ignorin accents.

---

**Un petit truc per a Java:** Si mai has d'unir o modificar un `String` dins d'un bucle que es repeteix moltes vegades (per exemple, 10.000 vegades), no facis servir el signe `+` ni els mètodes d'aquesta llista, perquè crearàs milers d'objectes en memòria. En aquests casos, fes servir la classe **`StringBuilder`**.
