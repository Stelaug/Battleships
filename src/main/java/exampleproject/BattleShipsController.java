package exampleproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class BattleShipsController{
    @FXML
    private TextArea textarea;

    @FXML
    private Label Player1Lbl, Player2Lbl;

    @FXML
    private Button StartBtn, SaveBtn, LoadBtn;

    Board board = new Board();
    SaveBattleShips handle = new SaveBattleShips();

    @FXML
    private void StartButtonClick() {
        //Creates a new board
        Board newBoard = new Board();
        //Goes through each button in the current changedSquares
        for (Button btn : board.getButtons().keySet()) {
            if (btn != null) {
                //If the button is not null it add the button and null value to the new changedSquare map
                newBoard.addButton(btn, null);
            }
            // Clear styles for all buttons
            btn.setStyle(null);
        }
        //Makes it so that the current player is correctly highlighted and the text area is cleared
        Player1Lbl.setStyle("-fx-background-color:rgb(154, 255, 120);");
        Player2Lbl.setStyle(null);
        textarea.setText("Starting a new game");

        //Overwrites the old board
        board = newBoard;
    }

    @FXML
    private void LoadButtonClick() {
        //Makes newBoard the board from the saved file
        Board newBoard = handle.readFromFile();
        //Restores the buttons after deserialization cus button cannot be serialized
        newBoard.restoreButtons(board.getButtons());
        try {
            //Tries to restore the colours to the board
            System.out.println("Trying...");
            //Takes all the key values from the old board map (every button pressed, included those after saving)
            for (Button btn : board.getButtons().keySet()) {
                //Takes the boolean values from the saved state of the saved board and changes colour based on the bools value
                Boolean bool = newBoard.getStates().get(btn.getId());
                if (bool != null) {
                    if (bool) {
                        btn.setStyle("-fx-background-color: #FF6347;");
                    } else {
                        btn.setStyle("-fx-background-color:rgb(99, 99, 99);");
                    }
                }
                //If the bool is null it means it did not har a saved state in the saved board and thus will not have a colour
                else {
                    btn.setStyle(null);
                }

            }
            board = newBoard;
            //Makes sure the correct player is highlighted
            if (board.getCurPlayer().equals("p1")) {
                Player1Lbl.setStyle("-fx-background-color:rgb(154, 255, 120);");
                Player2Lbl.setStyle(null);
            }
            else {
                Player2Lbl.setStyle("-fx-background-color:rgb(154, 255, 120);");
                Player1Lbl.setStyle(null);
            }
        } catch (Exception e) {
            textarea.setText("Could not load because " + e.getMessage());
        }
    }

    @FXML
    private void SaveButtonClick() {
        textarea.setText(handle.saveToFile(board));
    }

    @FXML
    private void handleButtonClick(ActionEvent event) {
        Button sqr = (Button) event.getSource();
        String sqrIdFull = sqr.getId();
        String sqrId = sqrIdFull.substring(7);
        String playerId = sqrIdFull.substring(0, 4);
        String reply = board.placeMine(playerId, sqrId);
        System.out.println(board.getCurPlayer());

        if (board.getCurPlayer().equals("p1")) {
            Player1Lbl.setStyle("-fx-background-color:rgb(154, 255, 120);");
            Player2Lbl.setStyle(null);
        }
        else {
            Player2Lbl.setStyle("-fx-background-color:rgb(154, 255, 120);");
            Player1Lbl.setStyle(null);
        }

        textarea.setText(reply);

        if (reply.equals("Hit")) {
            board.addButton(sqr, true);
            sqr.setStyle("-fx-background-color: #FF6347;");
        }
        else if (reply.equals("Nothing there")) {
            board.addButton(sqr, false);
            sqr.setStyle("-fx-background-color:rgb(99, 99, 99);");
        }
        if (board.getGameOver()) {
            if (board.getCurPlayer().equals("p1")) {
                textarea.setText("Game over. Player 2 has won!!");
                Player2Lbl.setStyle("-fx-background-color:rgb(120, 181, 255);");
                Player1Lbl.setStyle(null);
            }
            else {
                textarea.setText("Game over. Player 1 has won!!");
                Player1Lbl.setStyle("-fx-background-color:rgb(120, 181, 255);");
                Player2Lbl.setStyle(null);
            }
        }
    }
}