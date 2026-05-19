package graphe.outils;

import graphe.modele.IGraphe;
import graphe.modele.IEntite;
import graphe.modele.NatureRelation;
import graphe.modele.RelationEntrante;

import java.util.HashSet;
import java.util.Set;

public final class AlgorithmesGraphe {

    /*
       Retourne les entités qui dépendent directement de la cible
       via une seule arête de dépendance statique (CONTIENT exclue). */
    public static Set<IEntite> dependantsDirects(IGraphe graphe, IEntite cible) {
        Set<IEntite> resultat = new HashSet<>();
        for (RelationEntrante r : graphe.relationsEntrantes(cible)) {
            if (r.nature().estDependanceStatique()) resultat.add(r.source());
        }
        return resultat;
    }

    /*
       Retourne les dépendants directs de la cible, puis pour chacun remonte
       la chaîne CONTIENT : types contenants, puis le premier paquetage inclus,
       sans jamais dépasser ce premier paquetage. */
    public static Set<IEntite> dependantsElargis(IGraphe graphe, IEntite cible) {
        Set<IEntite> resultat = new HashSet<>();
        for (IEntite dependant : dependantsDirects(graphe, cible)) {
            resultat.add(dependant);
            ajouterContenants(graphe, dependant, resultat);
        }
        return resultat;
    }

    /*
       Remonte tous les contenants directs d'une entité via CONTIENT.
       Pour chaque contenant :
       - si c'est un type (classe interne...) : on l'ajoute et on continue de remonter
       - si c'est un paquetage : on l'ajoute et on s'arrête */
    private static void ajouterContenants(IGraphe graphe, IEntite entite, Set<IEntite> accumul) {
        for (RelationEntrante r : graphe.relationsEntrantes(entite)) {
            if (r.nature() != NatureRelation.CONTIENT) continue;
            IEntite contenant = r.source();
            if (accumul.contains(contenant)) continue;
            accumul.add(contenant);
            if (contenant.estType()) ajouterContenants(graphe, contenant, accumul);
        }
    }
}