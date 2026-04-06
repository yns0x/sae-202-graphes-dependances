package graphe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MatriceAdjacenceTest {

    @Test
    void ajoutSommetTest() {
        MatriceAdjacence g = new MatriceAdjacence();
        g.ajouterSommet("Chenille");
        assertTrue(g.sommetsExiste("Chenille"));
    }

    @Test
    void SommetDoublonsTest() {
        MatriceAdjacence g = new MatriceAdjacence();
        g.ajouterSommet("Chenille");
        g.ajouterSommet("Chenille");
        assertEquals(1, g.getSommets().size());
    }

    @Test
    void ArcVoisinsTest() {
        MatriceAdjacence g = new MatriceAdjacence();
        g.ajouterArrete("Chenille", "Anneau", "create");
        assertEquals(1, g.getVoisins("Chenille").size());
    }

    @Test
    void SommetsArcDansMatriceTest() {
        MatriceAdjacence g = new MatriceAdjacence();
        g.ajouterArrete("Chenille", "Anneau", "create");
        assertTrue(g.sommetsExiste("Chenille"));
        assertTrue(g.sommetsExiste("Anneau"));
    }

    @Test
    void VoisinsInexistantsTest() {
        MatriceAdjacence g = new MatriceAdjacence();
        assertEquals(0, g.getVoisins("Inexistant").size());
    }
}