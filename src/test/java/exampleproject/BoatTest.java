package exampleproject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class BoatTest {
    private Boat boat;

    @BeforeEach
    public void setup () {
        boat = new Boat();
    }

    @Test
    @DisplayName("Test konstruktør")
    public void testKonstruktør() {
        Square A1 = new Square("A1");
        Square A2 = new Square("A2");
        Square A3 = new Square("A3");
        Square A4 = new Square("A4");
        Square A5 = new Square("A5");
        Square A6 = new Square("A6");
        List<Square> list1 = List.of(A1, A2);
        List<Square> newList1 = new ArrayList<>(list1);
        List<Square> list2 = List.of(A1);
        List<Square> newList2 = new ArrayList<>(list2);
        List<Square> list3 = List.of(A1, A2, A3, A4, A5, A6);
        List<Square> newList3 = new ArrayList<>(list3);

        boat = new Boat(2, newList1, "p1");

        assertTrue(boat.getSquares().size() == 2);
        assertEquals(newList1, boat.getSquares());

        assertThrows(IllegalArgumentException.class, () -> {
            boat = new Boat(3, newList1, "p1");
            boat = new Boat(1, newList2, "p1");
            boat = new Boat(6, newList3, "p1");
        });
    }

    @Test
    @DisplayName("Test takeHit")
    public void testTakeHit() {
        Square A1 = new Square("A1");
        Square A2 = new Square("A2");
        List<Square> list1 = List.of(A1, A2);
        List<Square> newList1 = new ArrayList<>(list1);
        boat = new Boat(2, newList1, "p1");

        boat.takeHit(A1);

        assertTrue(boat.getSquares().size() == 1);
        newList1.remove(A1);
        assertEquals(newList1, boat.getSquares());
    }
}
