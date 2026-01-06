package  org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestNiveauDeMer {
    NiveauDeMer nm;

    @BeforeEach
    void setUp() {
        nm = new NiveauDeMer();
        nm.setNiveau(2, 5, 10); // initialisation des seuils avant chaque test
    }

    @Test
    void testGetNiveau() throws HorsNiveauException {
        assertEquals(NiveauDeMer.Niveau.Faible, nm.getNiveau(2));
        assertEquals(NiveauDeMer.Niveau.Faible, nm.getNiveau(4));
        assertEquals(NiveauDeMer.Niveau.Moyen, nm.getNiveau(5));
        assertEquals(NiveauDeMer.Niveau.Moyen, nm.getNiveau(9));
        assertEquals(NiveauDeMer.Niveau.Eleve, nm.getNiveau(10));
        assertEquals(NiveauDeMer.Niveau.Eleve, nm.getNiveau(11));
        assertThrows(HorsNiveauException.class, () -> {
            nm.getNiveau(1);
        });
        assertThrows(HorsNiveauException.class, () -> {
            nm.getNiveau(-1);
        });
    }

    @Test
    void testSetNiveau() throws  IllegalArgumentException {
        nm.setNiveau(1, 4, 8);
        assertEquals(1, nm.getNiveauFaible());
        assertEquals(4, nm.getNiveauMoyen());
        assertEquals(8, nm.getNiveauEleve());
        assertThrows(IllegalArgumentException.class, () -> {
            nm.setNiveau(2, 5, 3);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            nm.setNiveau(-1, 5, 3);
        });
    }

    @Test
    void testGetNiveauFaible() throws HorsNiveauException {
        assertEquals(2, nm.getNiveauFaible());

    }

    @Test
    void testGetNiveauMoyen() throws HorsNiveauException {
        assertEquals(5, nm.getNiveauMoyen());
    }
    @Test
    void testGetNiveauEleve() throws HorsNiveauException {
        assertEquals(10, nm.getNiveauEleve());
    }
}
