# 📚 Programació — CP 2026

El meu projecte d'Eclipse del curs. Cada classe `.java` té al costat **el seu apunt `.md` amb el mateix nom**: quan vas a buscar la classe, hi trobes l'explicació. Els apunts fan servir exactament els mateixos exemples, línies i comentaris que hi ha al codi.

## 🗺️ Índex (en ordre de classe)

| # | Classe | Apunt | Tema |
|---|--------|-------|------|
| 1 | `EstaClaseEsMuyImportante` | [EstaClaseEsMuyImportante.md](src/EstaClaseEsMuyImportante.md) | L'esquelet de tot programa: `class`, `main`, `{ }`, `;` |
| 2 | `MiPrimerPrograma` | [MiPrimerPrograma.md](src/MiPrimerPrograma.md) | `println`, comentaris `//`, ordre seqüencial |
| 3 | `ProblemasIntroJoel.HelloWorld` | [HelloWorld.md](src/ProblemasIntroJoel/HelloWorld.md) | Hello World, `package`, el `TODO` d'Eclipse |
| 4 | `Variables` | [Variables.md](src/Variables.md) | Què és una variable, tipus, `"a"` vs `a` |
| 5 | `VariablesInt` | [VariablesInt.md](src/VariablesInt.md) | Assignar, operar, acumular, prioritat `*` / `+` |
| 6 | `VariablesString` | [VariablesString.md](src/VariablesString.md) | Text i concatenació amb `+` |
| 7 | `elScanner.TuAmigoElScanner` | [TuAmigoElScanner.md](src/elScanner/TuAmigoElScanner.md) | Llegir del teclat: `nextInt`, `nextDouble`, `nextLine` |
| 8 | `ProblemasIntroJoel.PaAmbTomaquet` | [PaAmbTomaquet.md](src/ProblemasIntroJoel/PaAmbTomaquet.md) | Exercici: declarar → llegir → muntar → escriure |
| 9 | `alternativesifs.ElTeuAmicIf` | [ElTeuAmicIf.md](src/alternativesifs/ElTeuAmicIf.md) | `if` / `else`: triar entre dos camins |
| 10 | `alternativesifs.ElTeuAmicElseIf` | [ElTeuAmicElseIf.md](src/alternativesifs/ElTeuAmicElseIf.md) | `else if`: més camins, només entra al primer `true` |
| 11 | `alternativesifs.operadoresLogicos` | [operadoresLogicos.md](src/alternativesifs/operadoresLogicos.md) | `>` `<` `>=` `<=` `==` `!=`, `!`, OR `\|\|`, AND `&&` |
| 12 | `ProblemasJOEL.Eleccions2020` | [Eleccions2020.md](src/ProblemasJOEL/Eleccions2020.md) | Exercici: qui guanya entre dos (sense empat) |
| 13 | `ProblemasJOEL.Eleccions20202` | [Eleccions20202.md](src/ProblemasJOEL/Eleccions20202.md) | Exercici: dos candidats + empat amb `else` |
| 14 | `ProblemasJOEL.Eleccions20203` | [Eleccions20203.md](src/ProblemasJOEL/Eleccions20203.md) | Exercici: tres candidats amb `&&` |
| 15 | `alternativesifs.modulos` | [modulos.md](src/alternativesifs/modulos.md) | `/` i `%`, parells/senars, divisió entera, `long`, segons → anys |
| 16 | `alternativesswitch.exempleNum` | [exempleNum.md](src/alternativesswitch/exempleNum.md) | `switch` amb números, `break` i caiguda, `case 12, 1, 2:`, `i++` |
| 17 | `alternativesswitch.exempleString` | [exempleString.md](src/alternativesswitch/exempleString.md) | `switch` amb text: `case "cafe":` |
| 18 | `introbucles.IntroduccioWhile` | [IntroduccioWhile.md](src/introbucles/IntroduccioWhile.md) | `while`: bucle infinit, comptador, bucle per verificar |
| 19 | `introbucles.introduccioFor` | [introduccioFor.md](src/introbucles/introduccioFor.md) | `for`: inici/condició/increment, comptar enrere, increments raros |
| 20 | `ProblemasJOEL.segonDeBucles` | [segonDeBucles.md](src/ProblemasJOEL/segonDeBucles.md) | Exercici: casos de prova amb bucles niuats (`for` i `while`), `/* */` |
| 21 | `buclesAcumulador.ElAcumulador` | [ElAcumulador.md](src/buclesAcumulador/ElAcumulador.md) | Comptador vs acumulador, sumar amb `for` / `while`, `Random` |
| 22 | `operacionsStrings.novaContrasenya` | [novaContrasenya.md](src/operacionsStrings/novaContrasenya.md) | Strings: `equals`, `length`, `strip`, `charAt`, `Character.isDigit`... |
| 23 | `arrays.IntroArrays` | [IntroArrays.md](src/arrays/IntroArrays.md) | Arrays: crear, escriure, llegir, recórrer, omplir |
| 24 | `arrays.PrimerArray1` | [PrimerArray1.md](src/arrays/PrimerArray1.md) | Exercici: omplir un array i consultar una posició |
| 25 | `arrays.exemplesSplit` | [exemplesSplit.md](src/arrays/exemplesSplit.md) | `split()` i el bucle for-each |
| 26 | `Listas.IntroListas` | [IntroListas.md](src/Listas/IntroListas.md) | `ArrayList`: `add`, `get`, `set`, `remove`, `size` |
| 27 | `Listas.LlistesStrings` | [LlistesStrings.md](src/Listas/LlistesStrings.md) | Llistes de text: `remove` per valor, `contains` |
| 28 | `Listas.Dominados` | [Dominados.md](src/Listas/Dominados.md) | Exercici: array → llista, comparar llistes posició a posició |

## 📦 Paquets

Cada paquet té el seu `README.md` amb una explicació breu i els enllaços als seus apunts.

| Paquet | De què va |
|--------|-----------|
| [src (default package)](src/README.md) | Fonaments: `main`, `println`, variables |
| [elScanner](src/elScanner/README.md) | Llegir del teclat amb l'`Scanner` |
| [ProblemasIntroJoel](src/ProblemasIntroJoel/README.md) | Primers exercicis: Hello World i Pa amb tomàquet |
| [alternativesifs](src/alternativesifs/README.md) | `if`, `else if`, operadors lògics i el residu `%` |
| [ProblemasJOEL](src/ProblemasJOEL/README.md) | Exercicis: Eleccions (`if`) i casos de prova (bucles) |
| [alternativesswitch](src/alternativesswitch/README.md) | El `switch` |
| [introbucles](src/introbucles/README.md) | Bucles: `while` i `for` |
| [buclesAcumulador](src/buclesAcumulador/README.md) | Acumuladors dins dels bucles |
| [operacionsStrings](src/operacionsStrings/README.md) | Operacions amb text (`equals`, `length`, `charAt`...) |
| [arrays](src/arrays/README.md) | Arrays, `split` i for-each |
| [Listas](src/Listas/README.md) | Llistes (`ArrayList`) |

### Llegenda dels apunts

> [!NOTE]
> Informació addicional o detall que convé saber.

> [!TIP]
> Truc o consell pràctic.

> [!WARNING]
> Error típic. Compte!

### Chuleta ràpida

```java
public class NomClasse {                      // la classe es diu igual que el fitxer
    public static void main(String[] args) {  // aquí comença el programa
        System.out.println("text");           // imprimeix i salta de línia
        int a = 0;                            // número enter
        double d = 2.5;                       // número amb decimals
        String s = "hola";                    // text (entre cometes)
        boolean b = true;                     // true / false
    }
}
```

---

# Estructura del projecte, Eclipse i Git

## 🗂️ Què hi ha dins la carpeta del projecte

```
CP-2026/
├── README.md             ← aquest fitxer (índex + com funciona el projecte)
├── .gitignore            ← diu a Git quins fitxers NO ha de guardar
├── .project              ← fitxer d'Eclipse (configuració del projecte)
├── .classpath            ← fitxer d'Eclipse (on és el codi, quina versió de Java)
├── .settings/            ← més configuració d'Eclipse
├── src/                  ← 💡 EL MEU CODI (.java) + els apunts (.md)
│   ├── README.md              ← índex del paquet (n'hi ha un a cada carpeta)
│   ├── MiPrimerPrograma.java
│   ├── MiPrimerPrograma.md        ← apunt de la classe del costat
│   ├── Variables.java
│   ├── Variables.md
│   ├── ...
│   ├── elScanner/                 ← un "package" (carpeta)
│   │   ├── TuAmigoElScanner.java
│   │   └── TuAmigoElScanner.md
│   ├── ProblemasIntroJoel/        ← un altre "package"
│   │   ├── HelloWorld.java
│   │   ├── HelloWorld.md
│   │   └── ...
│   ├── alternativesifs/           ← if, else if, operadors lògics
│   │   └── ...
│   ├── ProblemasJOEL/             ← exercicis (Eleccions...)
│   │   └── ...
│   ├── alternativesswitch/        ← switch
│   │   └── ...
│   ├── introbucles/               ← bucles (while, for)
│   │   └── ...
│   ├── buclesAcumulador/          ← acumuladors
│   │   └── ...
│   ├── operacionsStrings/         ← mètodes de String
│   │   └── ...
│   ├── arrays/                    ← arrays, split
│   │   └── ...
│   └── Listas/                    ← ArrayList
│       └── ...
└── bin/                  ← ⚙️ CODI COMPILAT (.class) → el genera Eclipse sol
```

> [!NOTE]
> Els fitxers que comencen amb punt (`.project`, `.classpath`, `.gitignore`...) són fitxers "ocults". No els toques a mà: els gestiona Eclipse (o Git).

> [!TIP]
> A Eclipse, fes doble clic a un `.md` del Package Explorer per obrir-lo. Si et surt com a text pla, clic dret → **Open With → Generic Text Editor** o obre'l des de GitHub / VS Code per veure'l "bonic" (taules, diagrames...).

## ⚙️ `src` vs `bin`: de `.java` a `.class`

Jo escric codi que entén una persona (`.java`). L'ordinador no l'executa directament: primer s'ha de **compilar** (traduir) a un format que entén Java (`.class`).

```mermaid
flowchart LR
    A["✍️ src/MiPrimerPrograma.java<br/>(ho escric jo)"] -- "Eclipse compila<br/>(cada cop que guardo)" --> B["⚙️ bin/MiPrimerPrograma.class<br/>(ho genera Eclipse)"]
    B -- "Run ▶️" --> C["🖥️ Consola<br/>Lecuhga<br/>Hola<br/>Escarola"]
```

- Cada vegada que guardo (`Ctrl + S`), Eclipse torna a compilar i reescriu els `.class`.
- Per tant, els `.class` **no cal guardar-los a Git**: es poden tornar a generar sempre.

## 📦 Els packages (carpetes dins de `src`)

Quan una classe està dins d'una carpeta de `src`, la primera línia del fitxer ha de dir en quina carpeta (package) és:

```java
package ProblemasIntroJoel;
```

```java
package elScanner;
```

| Fitxer | Primera línia |
|--------|---------------|
| `src/MiPrimerPrograma.java` | *(cap, està directament a `src`)* — és el "default package" |
| `src/elScanner/TuAmigoElScanner.java` | `package elScanner;` |
| `src/ProblemasIntroJoel/HelloWorld.java` | `package ProblemasIntroJoel;` |

> [!WARNING]
> Si el nom del `package` no coincideix amb el nom de la carpeta, Eclipse marca error en vermell.

## 🙈 El `.gitignore`

El fitxer `.gitignore` (a l'arrel del projecte) conté:

```gitignore
# Fitxers compilats per Eclipse (.class): es regeneren sols, no es pugen
bin/
```

- Cada línia és un patró de fitxers/carpetes que Git **ignorarà**.
- `bin/` → ignora tota la carpeta `bin` i el que hi hagi a dins.
- Les línies que comencen amb `#` són comentaris (com el `//` de Java).

> [!NOTE]
> El `.gitignore` només afecta fitxers que Git **encara no seguia**. Com que abans ja s'havien pujat alguns `.class`, s'han hagut de treure del seguiment amb:
>
> ```bash
> git rm -r --cached bin
> ```
>
> `--cached` vol dir "treu-ho de Git però **no ho esborris del disc**". La carpeta `bin` continua existint al meu ordinador; simplement Git ja no la mira.

## 📝 Commits amb missatges que s'entenguin

Un commit és una "foto" del projecte en un moment. El missatge serveix per saber què vaig canviar.

| ❌ Malament | ✅ Bé |
|------------|------|
| `a` | `Primer programa amb println` |
| `aaa` | `Exemples de variables int` |
| `aa` | `Exercici PaAmbTomaquet amb Scanner` |

D'aquí a un mes, "aaa" no em dirà res. "Exercici PaAmbTomaquet amb Scanner", sí.
