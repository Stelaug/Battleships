package exampleproject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class BoardTest {
    private Board brd;
    private List<String> expected;

    @BeforeEach
    public void setup() {
        brd = new Board();
        expected = new ArrayList<>();
    }

    @Test
    @DisplayName("Board skal inneholde 100 squares")
    public void boardBoardTest() {
        expected = List.of(
        "A1",  "A2",  "A3", "A4", "A5", "A6", "A7", "A8", "A9", "A10",
        "B1",  "B2",  "B3", "B4", "B5", "B6", "B7", "B8", "B9", "B10",
        "C1",  "C2",  "C3", "C4", "C5", "C6", "C7", "C8", "C9", "C10",
        "D1",  "D2",  "D3", "D4", "D5", "D6", "D7", "D8", "D9", "D10",
        "E1",  "E2",  "E3", "E4", "E5", "E6", "E7", "E8", "E9", "E10",
        "F1",  "F2",  "F3", "F4", "F5", "F6", "F7", "F8", "F9", "F10",
        "G1",  "G2",  "G3", "G4", "G5", "G6", "G7", "G8", "G9", "G10",
        "H1",  "H2",  "H3", "H4", "H5", "H6", "H7", "H8", "H9", "H10",
        "I1",  "I2",  "I3", "I4", "I5", "I6", "I7", "I8", "I9", "I10",
        "J1",  "J2",  "J3", "J4", "J5", "J6", "J7", "J8", "J9", "J10");

        assertEquals(expected.size(), brd.getBoard().size());
        for (int i = 0; i < expected.size(); i++) {
            assertEquals(expected.get(i), brd.getBoard().get(i).getId(), "Sjekker at id-en til squares stemmer");
        }
    }

    @Test
    @DisplayName("Sjekker at båtene blir plassert riktig og ikke er null")
    public void placeBoatsTest() {
        assertTrue(brd.getP1().size() == 5);
        assertTrue(brd.getP2().size() == 5);
        for (Boat boat : brd.getP1()) {
            assertFalse(boat == null || boat.getSquares().size() == 0);
        }
    }

    @Test
    @DisplayName("Test gameOver med placeMine, boat.takeHit og shipSunk")
    public void testGameOver() {
        Square A7 = brd.getBoard().get(6);
        Square A8 = brd.getBoard().get(7);
        List<Square> list = List.of(A7, A8);
        List<Square> newList = new ArrayList<>(list);
        brd.shipSunk(brd.getp1(0), "p1");
        brd.shipSunk(brd.getp1(0), "p1");
        brd.shipSunk(brd.getp1(0), "p1");
        brd.shipSunk(brd.getp1(0), "p1");
        assertTrue(brd.getP1().size() == 1);
        assertFalse(brd.getGameOver());
        brd.getP1().add(new Boat(2, newList, "p1"));
        brd.shipSunk(brd.getp1(0), "p1");
        brd.setCurPlayer("p2");
        brd.placeMine("plr2", "A8");
        brd.setCurPlayer("p2");
        brd.placeMine("plr2", "A7");
        assertTrue(brd.getGameOver());
    }
}