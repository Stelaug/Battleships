package exampleproject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class SquareTest {
    private Square sqr;
    private List<String> expected;

    @BeforeEach
    public void setup() {
        sqr = new Square("A3");
        expected = new ArrayList<>();
    }

    @Test
    @DisplayName("Test constructor")
    public void testConstructor() {
        assertEquals("A3", sqr.getId(), "Rett id på ruten");
        assertThrows(IllegalArgumentException.class, () -> {
            sqr = new Square("null");
            sqr = new Square("       ");
        });
    }

    @Test
    @DisplayName("OccupySpace test")
    public void occupySpaceTest() {
        sqr.occupySquare("p1");
        String player = "p1";
        expected = List.of(player);

        assertThrows(IllegalArgumentException.class, () -> {
            sqr.occupySquare("  ");
        });
        assertThrows(IllegalStateException.class, () -> {
            sqr.occupySquare("p1");
        });

        assertEquals(sqr.getPlayers(), expected);
    }

    @Test
    @DisplayName("sjekke player listen")
    public void removePlayer() {
        sqr.occupySquare("p2");

        assertTrue(sqr.getPlayers().contains("p2"));
        assertThrows(IllegalStateException.class, () -> {
            sqr.removePlayer("p1");
        });
        sqr.removePlayer("p2");

        expected = new ArrayList<>();
        assertEquals(expected, sqr.getPlayers());
    }
}
