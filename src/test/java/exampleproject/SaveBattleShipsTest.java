package exampleproject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class SaveBattleShipsTest {
    private SaveBattleShips handle;
    private Board board;

    @BeforeEach
    @DisplayName("Setup")
    public void setup() {
        board = new Board();
        handle = new SaveBattleShips();
    }

    @Test
    @DisplayName("Test save")
    public void testSaveToFile() {
        String result = handle.saveToFile(board);
        //Makes sure the correct response is given from the method
        assertEquals("file saved :D", result);

        File file = new File("save.txt");
        //Checks if the file actually exists
        assertTrue(file.exists());
    }

    @Test
    @DisplayName("Test load")
    public void testLoadFromFile() {
        handle.saveToFile(board);

        Board readBoard = handle.readFromFile();
        //Board should not be null in this case
        assertNotNull(readBoard);

        //Everything should be the same since they are the same board
        assertEquals(board.getGameOver(), readBoard.getGameOver());
        assertEquals(board.getBoard().size(), readBoard.getBoard().size());
        assertEquals(board.getP1().size(), readBoard.getP1().size());
        assertEquals(board.getP2().size(), readBoard.getP2().size());
    }
}
