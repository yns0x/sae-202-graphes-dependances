# SAE 2.02 — Graphes de dépendances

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