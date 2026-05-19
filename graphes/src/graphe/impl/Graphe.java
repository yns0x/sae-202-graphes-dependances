package graphe.impl;

import graphe.modele.IGraphe;
import graphe.modele.IEntite;
import graphe.modele.NatureRelation;
import graphe.modele.RelationEntrante;
import graphe.modele.RelationSortante;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
   Implémentation de IGraphe par liste d'adjacence
   Chaque entité (sommet) est associée à ses relations sortantes et entrantes
   L'unicité des entités est basée sur leur nom (voir Entite.equals) */
public final class Graphe implements IGraphe {

    private final Map<IEntite, Set<RelationSortante>> sortantes = new HashMap<>();
    private final Map<IEntite, Set<RelationEntrante>> entrantes  = new HashMap<>();

    /*
       Ajoute une entité si elle n'est pas déjà présente (comparaison par nom).
       Retourne true si ajoutée, false sinon. */
    @Override
    public boolean ajouterEntite(IEntite entite) {
        if (sortantes.containsKey(entite)) return false;
        sortantes.put(entite, new HashSet<>());
        entrantes.put(entite, new HashSet<>());
        return true;
    }

    /*
       Ajoute une relation orientée source → cible.
       Crée automatiquement les entités absentes.
       Retourne false si la relation (même triplet source/cible/nature) existe déjà. */
    @Override
    public boolean ajouterRelation(IEntite source, IEntite cible, NatureRelation nature) {
        ajouterEntite(source);
        ajouterEntite(cible);

        RelationSortante rs = new RelationSortante(cible, nature);
        RelationEntrante re = new RelationEntrante(source, nature);

        boolean ajoutee = sortantes.get(source).add(rs);
        entrantes.get(cible).add(re);
        return ajoutee;
    }

    /*
       Retourne une vue non modifiable de l'ensemble des entités. */
    @Override
    public Set<IEntite> entites() {
        return Collections.unmodifiableSet(sortantes.keySet());
    }

    /*
       Retourne les relations sortantes d'une entité.
       Retourne un ensemble vide si l'entité est inconnue. */
    @Override
    public Set<RelationSortante> relationsSortantes(IEntite source) {
        Set<RelationSortante> rs = sortantes.get(source);
        if (rs == null) return Collections.emptySet();
        return Collections.unmodifiableSet(rs);
    }

    /*
       Retourne les relations entrantes d'une entité.
       Retourne un ensemble vide si l'entité est inconnue. */
    @Override
    public Set<RelationEntrante> relationsEntrantes(IEntite cible) {
        Set<RelationEntrante> re = entrantes.get(cible);
        if (re == null) return Collections.emptySet();
        return Collections.unmodifiableSet(re);
    }
}
