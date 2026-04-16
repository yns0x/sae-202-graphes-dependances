# SAE 2.02 - Graphes de dépendances des classes en JAVA

### Membres du groupe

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

## PS pour M. Giustignano : pour ce sprint, nous avons choisi de push quand le sprint complet a été fini, voulez-vous pour la suite que je commit et push au fur et à mesure les petits changements afin de mieux suivre notre avancée ?

## Sprint 2
