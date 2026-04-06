package graphe;

public class Arc {
    private final Sommet s1;
    private final Sommet s2;
    private final String etiquette;

    public Arc(String s01, String s02, String e){
        s1 = new Sommet(s01);
        s2 = new Sommet(s02);
        etiquette = e;
    }

    public Sommet getS1() { return s1; }

    public Sommet getS2() { return s2; }

    public String getEtiquette() { return etiquette; }

    public String toString() {
        return s1.getNom() + "---- " + etiquette + "---> " + s2.getNom();
    }
}
