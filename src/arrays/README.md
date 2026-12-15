# 📦 `arrays` — Moltes dades en una sola variable

[🏠 Índex general](../../README.md) · [⬆️ src](../README.md)

Un **array** és una variable amb **moltes caselles numerades** (de la 0 a `length - 1`), totes del mateix tipus. La mida es decideix en crear-lo i **no pot canviar**.

```java
int[] array = new int[10];                     // crear: 10 caselles, totes a 0
array[0] = 7;                                  // escriure
System.out.println(array[0]);                  // llegir
for (int i = 0; i < array.length; i++) {       // recórrer (el 99.9% dels for d'arrays)
	System.out.println(array[i]);
}
String[] paraules = text.split(" ");          // trossejar un text en un array
for (String p : paraules) { ... }              // for-each: per a cada element
```

## 📄 Apunts d'aquest paquet

| Classe | Apunt | De què va |
|--------|-------|-----------|
| `IntroArrays` | [IntroArrays.md](IntroArrays.md) | Crear, escriure, llegir, recórrer; omplir amb `Random` i amb el teclat; l'error de posició fora de rang |
| `PrimerArray1` | [PrimerArray1.md](PrimerArray1.md) | Exercici: mida per teclat, omplir, imprimir i consultar una posició |
| `exemplesSplit` | [exemplesSplit.md](exemplesSplit.md) | `split()` per espais i per comes, i el bucle for-each |

## 🗂️ Altres paquets

| Paquet | De què va |
|--------|-----------|
| [src (default package)](../README.md) | Fonaments: `main`, `println`, variables |
| [elScanner](../elScanner/README.md) | Llegir del teclat amb l'`Scanner` |
| [ProblemasIntroJoel](../ProblemasIntroJoel/README.md) | Primers exercicis: Hello World i Pa amb tomàquet |
| [alternativesifs](../alternativesifs/README.md) | `if`, `else if`, operadors lògics i el residu `%` |
| [ProblemasJOEL](../ProblemasJOEL/README.md) | Exercicis: Eleccions (`if`) i casos de prova (bucles) |
| [alternativesswitch](../alternativesswitch/README.md) | El `switch` |
| [introbucles](../introbucles/README.md) | Bucles: `while` i `for` |
| [buclesAcumulador](../buclesAcumulador/README.md) | Acumuladors dins dels bucles |
| [operacionsStrings](../operacionsStrings/README.md) | Operacions amb text (`equals`, `length`, `charAt`...) |
| [Listas](../Listas/README.md) | Llistes (`ArrayList`) |
