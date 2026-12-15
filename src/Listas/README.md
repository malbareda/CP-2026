# 📦 `Listas` — Llistes: arrays que creixen

[🏠 Índex general](../../README.md) · [⬆️ src](../README.md)

Una **llista** (`ArrayList`) és com un [array](../arrays/README.md), però **la mida no és fixa**: comença buida, creix amb `add` i s'encongeix amb `remove`. A més, es pot imprimir directament.

```java
ArrayList<Integer> lista = new ArrayList<>();  // Integer, no int
lista.add(4);              // afegir al final
lista.add(2, 8);           // inserir a la posició 2
lista.get(3);              // llegir       (= array[3])
lista.set(3, 789);         // substituir   (= array[3] = 789)
lista.remove(1);           // treure la posició 1
lista.size();              // quants n'hi ha (= array.length)
```

| | Array | Llista |
|---|---|---|
| Mida | Fixa | Creix i s'encongeix |
| Llegir / escriure | `a[i]` / `a[i] = x` | `get(i)` / `set(i, x)` |
| Quants | `.length` | `.size()` |

## 📄 Apunts d'aquest paquet

| Classe | Apunt | De què va |
|--------|-------|-----------|
| `IntroListas` | [IntroListas.md](IntroListas.md) | Crear una llista, `Integer` vs `int`, `add`, `get`, `set`, `remove`, `size` |
| `LlistesStrings` | [LlistesStrings.md](LlistesStrings.md) | Llistes de text: `remove` per valor (només el primer), `while(ls.remove(...));`, `contains` |
| `Dominados` | [Dominados.md](Dominados.md) | Exercici: array → llista, tres llistes en paral·lel, comparar posició a posició |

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
| [arrays](../arrays/README.md) | Arrays, `split` i for-each |
