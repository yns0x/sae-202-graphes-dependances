package graphe;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

public class ListeAdjacence implements IGraphe {
    private HashMap<String, List<Arc>> adjacence;

    public ListeAdjacence() {
        adjacence = new HashMap<>();
    }

    @Override
    public void ajouterSommet(String nom) {
        if (!adjacence.containsKey(nom))
            adjacence.put(nom, new ArrayList<>());
    }

    @Override
    public void ajouterArrete(String s1, String s2, String etiquette) {
        ajouterSommet(s1);
        ajouterSommet(s2);
        adjacence.get(s1).add(new Arc(s1, s2, etiquette));
    }

    @Override
    public List<Arc> getVoisins(String nom) {
        if (!adjacence.containsKey(nom)) return new ArrayList<>();
        return adjacence.get(nom);
    }

    @Override
    public List<String> getSommets() {
        return new ArrayList<>(adjacence.keySet());
    }

    @Override
    public boolean sommetsExiste(String nom) {
        return adjacence.containsKey(nom);
    }

}
