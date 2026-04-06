package graphe;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

public class MatriceAdjacence implements IGraphe {
    private HashMap<String, HashMap<String, Arc>> matrice;

    public MatriceAdjacence() {
        matrice = new HashMap<>();
    }

    @Override
    public void ajouterSommet(String nom) {
        if (!matrice.containsKey(nom))
            matrice.put(nom, new HashMap<>());
    }

    @Override
    public void ajouterArrete(String s1, String s2, String etiquette) {
        ajouterSommet(s1);
        ajouterSommet(s2);
        matrice.get(s1).put(s2, new Arc(s1, s2, etiquette));
    }

    @Override
    public List<Arc> getVoisins(String nom) {
        if (!matrice.containsKey(nom)) return new ArrayList<>();
        return new ArrayList<>(matrice.get(nom).values());
    }

    @Override
    public List<String> getSommets() {
        return new ArrayList<>(matrice.keySet());
    }

    @Override
    public boolean sommetsExiste(String nom) {
        return matrice.containsKey(nom);
    }
}