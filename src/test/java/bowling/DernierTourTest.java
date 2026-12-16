package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DernierTourTest {

    private DernierTour tour;

    @BeforeEach
    public void setUp() {
        tour = new DernierTour();
    }

    @Test
    void testLancerNegatif() {
        assertThrows(IllegalArgumentException.class,
                () -> tour.enregistreLancer(-1));
    }

    @Test
    void testQuatriemeLancerInterdit() {
        tour.enregistreLancer(10);
        tour.enregistreLancer(10);
        tour.enregistreLancer(10);

        assertThrows(IllegalStateException.class,
                () -> tour.enregistreLancer(5));
    }

    @Test
    void testSpareAuDernierTour() {
        tour.enregistreLancer(6);
        tour.enregistreLancer(4);

        assertFalse(tour.estTermine());

        tour.enregistreLancer(7);

        assertTrue(tour.estTermine());
        assertEquals(17, tour.scoreCumule());
    }

    @Test
    void testAffichageDernierTour() {
        tour.enregistreLancer(10);
        tour.enregistreLancer(8);
        tour.enregistreLancer(2);

        assertEquals(
                "Tour# 10, premier Lancer: 10, secondLancer: 8, Troisième lancer: 2",
                tour.toString());
    }
}