package graphe;
import java.util.List;

public interface IGraphe {
    void ajouterSommet(String nom);
    void ajouterArrete(String s1, String s2, String etiquette);
    List<Arc> getVoisins(String nom);
    List<String> getSommets();
    boolean sommetsExiste(String nom);
}