package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TourTest {

    private Tour tour;

    @BeforeEach
    public void setUp() {
        tour = new Tour(9, new DernierTour());
    }

    @Test
    void testNumeroInferieurAUn() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tour(0, new DernierTour()));
    }

    @Test
    void testNumeroSuperieurANeuf() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tour(10, new DernierTour()));
    }

    @Test
    void testTourSuivantAbsent() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tour(5, null));
    }

    @Test
    void testNombreQuillesNegatif() {
        assertThrows(IllegalArgumentException.class,
                () -> tour.enregistreLancer(-1));
    }

    @Test
    void testNombreQuillesTropGrand() {
        tour.enregistreLancer(6);

        assertThrows(IllegalArgumentException.class,
                () -> tour.enregistreLancer(5));
    }

    @Test
    void testTroisiemeLancerInterdit() {
        tour.enregistreLancer(3);
        tour.enregistreLancer(2);

        assertThrows(IllegalStateException.class,
                () -> tour.enregistreLancer(1));
    }

    @Test
    void testAffichageTour() {
        tour.enregistreLancer(5);
        tour.enregistreLancer(3);

        assertEquals(
                "Tour# 9, premier Lancer: 5, secondLancer: 3",
                tour.toString());
    }
}