# Graphes de dépendances en Java : SAÉ 2.02

> Analyse des dépendances entre classes d'un projet : import de diagrammes de classes PlantUML,
> représentation en graphe orienté (liste et matrice d'adjacence), calcul des classes impactées
> par une modification, puis export PlantUML.

SAÉ 2.02 (Qualité de développement, POO, Mathématiques) · BUT Informatique, semestre 2 · Groupe 107 · Printemps 2026

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-25A162?style=flat&logo=junit5&logoColor=white)
![PlantUML](https://img.shields.io/badge/PlantUML-4B8BBE?style=flat)

## En bref

- **Structures de données** : graphe orienté étiqueté implémenté deux fois (`ListeAdjacence`,
  `MatriceAdjacence`) derrière une interface commune, puis un `Graphe` à relations entrantes et
  sortantes.
- **Algorithmes** : `dependantsDirects` et `dependantsElargis` (remontée de la chaîne de
  contenance jusqu'au paquetage) pour mesurer l'impact d'un changement.
- **Entrées / sorties** : `ImporteurPlantUml` (avec `ParseException`) et `ExportPlantUml`.
- **Tests** : 48 tests JUnit, tous au vert, dont les suites abstraites fournies par l'enseignant
  (`AbstractIGrapheTest`, `AbstractAlgorithmesGrapheTest`).

## Lancer les tests

```bash
javac -d out -cp "lib/*" $(find graphes -name '*.java')
java -jar lib/junit-platform-console-standalone-1.10.2.jar -cp "out:lib/*" --scan-classpath
```

Ou ouvrir le projet dans IntelliJ IDEA (modules `.iml` fournis) et lancer les tests.

## Membres du groupe

- Younes NECHE
- Maël ZOU ADRIANA
- Axel DUPOUY
- Swan VIGUERIE RENIER

**Groupe 107**

## Sprint 1

Nous avons implémenté de deux structures de données pour représenter deux types de graphes orientés différents.

- Sommet : Classe qui représente un nœud du graphe identifié par un String simple
- Arc : Classe qui représente un arc orienté entre deux sommets avec une étiquette optionnelle (comme "create")
- IGraphe : Une interface commune aux deux types de graphes
- ListeAdjacence : Structure qui représente une liste d'adjacence par HashMap<String, List<Arc>> (comme un dictionnaire avec comme clé le nom du sommet et valeur les sommets qui sont liée à celui-ci)
- MatriceAdjacence : Structure qui représente une matrice d'adjacence par HashMap<String, HashMap<String, Arc>> (Dictionnaire avec comme clé le nom du sommet et comme valeur directement les arcs [(S1, S2, "create"), (S1, S4, "use")])

Les deux classes sont testées avec JUnit dans ListeAdjacenceTest et MatriceAdjacenceTest pour vérifier leur bon fonctionnement pour les sprints suivants.

## Sprint 2

Nous avons créé une nouvelle classe Graphe qui implémente l'interface IGraphe fournie dans le repo qui est
basée sur une liste d'adjacence avec deux maps (relations sortantes et entrantes). Les tests sont dans GrapheTest qui hérite de AbstractIGrapheTest.
Nous avons implémenté les deux méthodes de la classe AlgorithmesGraphe :
- dependantsDirects : retourne les entités qui dépendent directement de la cible
  via une relation de dépendance statique
- dependantsElargis : retourne les dépendants directs puis remonte la chaîne
  CONTIENT jusqu'au premier paquetage inclus
Ces méthodes utilisent uniquement l'interface IGraphe.
Les tests sont dans AlgorithmesGrapheTest qui hérite de AbstractAlgorithmesGrapheTest.

### Ce qui marche
- tous les tests de AbstractIGrapheTest passent
- tous les tests de AbstractAlgorithmesGrapheTest passent

### Ce qui ne marche pas
- Rien de connu à ce jour