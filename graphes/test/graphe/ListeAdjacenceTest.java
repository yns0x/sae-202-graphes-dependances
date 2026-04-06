package graphe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ListeAdjacenceTest {

    @Test
    void ajoutSommetTest() {
        ListeAdjacence g = new ListeAdjacence();
        g.ajouterSommet("Chenille");
        assertTrue(g.sommetsExiste("Chenille"));
    }

    @Test
    void SommetDoublonsTest() {
        ListeAdjacence g = new ListeAdjacence();
        g.ajouterSommet("Chenille");
        g.ajouterSommet("Chenille");
        assertEquals(1, g.getSommets().size());
    }

    @Test
    void ArcVoisinsTest() {
        ListeAdjacence g = new ListeAdjacence();
        g.ajouterArrete("Chenille", "Anneau", "create");
        assertEquals(1, g.getVoisins("Chenille").size());
    }

    @Test
    void SommetsArcDansMatriceTest() {
        ListeAdjacence g = new ListeAdjacence();
        g.ajouterArrete("Chenille", "Anneau", "create");
        assertTrue(g.sommetsExiste("Chenille"));
        assertTrue(g.sommetsExiste("Anneau"));
    }

    @Test
    void VoisinsInexistantsTest() {
        ListeAdjacence g = new ListeAdjacence();
        assertEquals(0, g.getVoisins("Inexistant").size());
    }
}