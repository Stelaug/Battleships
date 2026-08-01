package exampleproject;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javafx.scene.control.Button;

public class Board implements Serializable {
    private Collection<Character> letters = List.of('A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J');
    private List<Square> board = new ArrayList<>();
    private Collection<Integer> boatLength = List.of(5, 4, 3, 3, 2);

    private transient Map<Button, Boolean> changedSquares = new HashMap<>();
    private Map<String, Boolean> buttonStates = new HashMap<>();

    private String curPlayer = "p1";
    private boolean gameOver = false;

    private List<Boat> p1 = new ArrayList<>();
    private List<Square> p1Mines = new ArrayList<>();
    private List<Boat> p2 = new ArrayList<>();
    private List<Square> p2Mines = new ArrayList<>();

    private boolean repeatBoatPlacing = false;
    private int sqr;

    public Board() {
        // Instansierer brettet
        instantiateBoard();
        placeBoats("p1");
        placeBoats("p2");
    }

    public void placeBoats(String player) {
        // Random plasering? ja[x] nei[]
        // Fast plassering? ja[] nei[x]
        // for kvar lengde båt per pers: tenker placeboats(p1)
        Random rand = new Random();
        for (int length : boatLength) {

            // for kvar båt: random bool (vertical), sqrs i liste sånn at Boat(lengde,
            // liste)
            Boolean isVertical = rand.nextBoolean();
            this.repeatBoatPlacing = false;

            // try catch outOfBounds squares
            Boat newBoat = new Boat();
            do {
                findUnoccupiedStrSqr(player);
                try {
                    System.out.println("Try");
                    try {
                        System.out.println("Try 2");
                        newBoat = new Boat(length, UpAndRight(player, length, sqr, isVertical), player);
                        repeatBoatPlacing = false;
                        if (newBoat == null || newBoat.getSquares() == null || newBoat.getSquares().isEmpty()) {
                            repeatBoatPlacing = true;
                        }
                    } catch (Exception e) {
                        System.out.println("caught");
                        newBoat = new Boat(length, DownAndLeft(player, length, sqr, isVertical), player);
                        repeatBoatPlacing = false;
                        if (newBoat == null || newBoat.getSquares() == null || newBoat.getSquares().isEmpty()) {
                            repeatBoatPlacing = true;
                        }
                    }
                } catch (Exception f) {
                    System.out.println("Trying again");
                    repeatBoatPlacing = true;
                }
            } while (repeatBoatPlacing);
            if (newBoat.getSquares() == null || newBoat.getSquares().isEmpty()) {
                throw new IllegalStateException("Boat placement failed: no squares assigned to boat.");
            }
            if (player.equals("p1")) {
                this.p1.add(newBoat);
            } else {
                this.p2.add(newBoat);
            }
            // slutt på for loop
        }
        System.out.println(this.p1);
        System.out.println(this.p2);
    }

    public String placeMine(String player, String sqr) {
        try {
            // Setup and variables
            if (gameOver) {
                throw new IllegalStateException("Game is over. Start new game by clicking the Start button");
            }
            Square minedSquare = new Square("Z10");
            for (Square square : board) {
                if (square.getId().equals(sqr)) {
                    minedSquare = square;
                    break;
                }
            }
            // System.out.println("Current Player: " + curPlayer);
            // System.out.println("Mined Square: " + minedSquare.getId());
            // System.out.println("p1Mines: " + p1Mines);
            // System.out.println("p2Mines: " + p2Mines);

            // Make sure player is p1 or p2
            if (player.equals("plr1")) {
                // if the board pressed is player 1's board it will set curPlayer to p1
                player = "p1";
            } else if (player.equals("plr2")) {
                // if the board pressed is player 2's board it will set curPlayer to p2
                player = "p2";
            } else {
                throw new IllegalArgumentException("Player must be plr1 or plr2");
            }

            // make sure the correct person takes their turn
            if (!(player.equals(curPlayer))) {
                throw new IllegalStateException("It is not your turn yet! It is " + curPlayer + "'s turn!!!");
            }

            // Validation
            if (minedSquare.getId().equals("Z10")) {
                throw new IllegalArgumentException("The mined square does not match with any on the board");
            }
            if ((curPlayer.equals("p1") && p1Mines.contains(minedSquare))
                    || (curPlayer.equals("p2") && p2Mines.contains(minedSquare))) {
                throw new IllegalArgumentException("You have already mined this space");
            }

            // P1 mines
            if (curPlayer.equals("p1")) {
                this.p1Mines.add(minedSquare);
                if (isSquareOccupied(minedSquare, "p2")) {
                    for (Boat boat : p2) {
                        if (boat.getSquares().contains(minedSquare)) {
                            boat.takeHit(minedSquare);
                            if (boat.getSquares().isEmpty()) {
                                shipSunk(boat, "p2");
                            }
                            curPlayer = "p2";
                            return "Hit";
                        }
                    }
                } else {
                    curPlayer = "p2";
                    return "Nothing there";
                }
            }
            // P2 mines
            else if (curPlayer.equals("p2")) {
                this.p2Mines.add(minedSquare);
                if (isSquareOccupied(minedSquare, "p1")) {
                    for (Boat boat : p1) {
                        if (boat.getSquares().contains(minedSquare)) {
                            boat.takeHit(minedSquare);
                            if (boat.getSquares().isEmpty()) {
                                shipSunk(boat, "p1");
                            }
                            curPlayer = "p1";
                            return "Hit";
                        }
                    }
                } else {
                    curPlayer = "p1";
                    return "Nothing there";
                }
            }
            return "This should never show. Something has gone wrong";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    private boolean isSquareOccupied(Square sqr, String player) {
        return sqr.getPlayers().contains(player);
    }

    private List<Square> UpAndRight(String player, int length, int sqr, boolean isVertical) {
        List<Square> sqrs = new ArrayList<>();

        if (isVertical) {
            for (int i = 0; i < length; i++) {
                int newSqr = sqr - 10 * i;
                ;
                if (isSquareOccupied(board.get(newSqr), player)) {
                    throw new IllegalStateException("Square occupied");
                }
                sqrs.add(board.get(newSqr));
            }
            this.repeatBoatPlacing = false;
        } else {
            for (int i = 0; i < length; i++) {
                int newSqr = sqr + i;
                if (!board.get(newSqr).getId().substring(0, 1).equals(board.get(sqr).getId().substring(0, 1))) {
                    throw new IllegalStateException("Square out of bounds");
                }
                if (isSquareOccupied(board.get(newSqr), player)) {
                    throw new IllegalStateException("Square occupied");
                }
                sqrs.add(board.get(newSqr));
            }
            this.repeatBoatPlacing = false;
        }
        return sqrs;
    }

    private List<Square> DownAndLeft(String player, int length, int sqr, boolean isVertical) {
        List<Square> sqrs = new ArrayList<>();
        if (isVertical) {
            for (int i = 0; i < length; i++) {
                int newSqr = sqr + 10 * i;
                if (board.get(newSqr).getPlayers().contains(player)) {
                    throw new IllegalStateException("Square occupied");
                }
                sqrs.add(board.get(newSqr));
            }
            this.repeatBoatPlacing = false;
            return sqrs;
        } else {
            for (int i = 0; i < length; i++) {
                int newSqr = sqr - i;
                if (board.get(newSqr).getId().substring(0, 1).equals(board.get(sqr).getId().substring(0, 1))) {
                    throw new IllegalStateException("Square out of bounds");
                }
                if (board.get(newSqr).getPlayers().contains(player)) {
                    throw new IllegalStateException("Square occupied");
                }
                sqrs.add(board.get(newSqr));
            }
            this.repeatBoatPlacing = false;
            return sqrs;
        }
    }

    private Square findUnoccupiedStrSqr(String player) {
        Random rand = new Random();
        this.sqr = rand.nextInt(100);
        Square startingSquare = board.get(this.sqr);
        // Dersom startingSquare er opptatt av denne playeren byttes startingSquare til
        // en annen
        while (startingSquare.getPlayers().contains(player)) {
            this.sqr = rand.nextInt(100);
            startingSquare = board.get(this.sqr);
        }
        return startingSquare;
    }

    private void instantiateBoard() {
        // 2d liste? ja[] nei [x]
        for (Character character : letters) {
            for (int i = 1; i <= 10; i++) {
                Square sqr = new Square(character + "" + i);
                board.add(sqr);
                // System.out.println(sqr.getId() + ", " + sqr.getIsOccupied());
            }
        }
    }

    public void shipSunk(Boat ship, String player) {
        if (player.equals("p1")) {
            System.out.println("Removed " + ship);
            this.p1.remove(ship);
        } else {
            this.p2.remove(ship);
        }
        for (Square sqr : ship.getSquares()) {
            sqr.removePlayer(player);
        }
        if (this.p1.isEmpty()) {
            this.gameOver = true;
        }
        if (this.p2.isEmpty()) {
            this.gameOver = true;
        }
    }

    public void addButton(Button btn, Boolean bool) {
        if (btn == null) {
            throw new IllegalArgumentException("Pressed button can not be null");
        }
        this.changedSquares.put(btn, bool);
    }

    public void saveButtonState() {
        for (Button button : changedSquares.keySet()) {
            buttonStates.put(button.getId(), changedSquares.get(button));
        }
    }

    public void restoreButtons(Map<Button, Boolean> existingButtons) {
        for (Button btn : existingButtons.keySet()) {
            Boolean state = buttonStates.get(btn.getId());
            if (state != null) {
                changedSquares.put(btn, state);
            }
        }
    }

    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        System.out.println("Restoring buttons...");
        // Reinitialize transient fields
        changedSquares = new HashMap<>();
    }

    public List<Square> getBoard() {
        return this.board;
    }

    //Funksjoner som kun blir brukt til testing
    public String getCurPlayer() {
        return this.curPlayer;
    }

    public List<Boat> getP1() {
        return p1;
    }

    public Boat getp1(Integer index) {
        return p1.get(index);
    }

    public List<Boat> getP2() {
        return p2;
    }

    public List<Square> getP1Mines() {
        return p1Mines;
    }

    public List<Square> getP2Mines() {
        return p2Mines;
    }

    public boolean getGameOver() {
        return this.gameOver;
    }

    public void setCurPlayer(String player) {
        this.curPlayer = player;
    }

    public Map<Button, Boolean> getButtons() {
        return this.changedSquares;
    }

    public Map<String, Boolean> getStates() {
        return this.buttonStates;
    }

    //Dette er en main funksjon for å teste funksjonaliteten til brettet
    public static void main(String[] args) {
        Board brd = new Board();
        // while (brd.gameOver == false) {
        // brd.placeMine();
        // }
        Square A7 = brd.getBoard().get(6);
        Square A8 = brd.getBoard().get(7);
        brd.getP1().remove(4);
        brd.getP1().remove(3);
        brd.getP1().remove(2);
        brd.getP1().remove(1);
        brd.getP1().remove(0);
        List<Square> list = List.of(A7, A8);
        List<Square> newList = new ArrayList<>(list);
        brd.getP1().add(new Boat(2, newList, "p1"));
        brd.placeMine("plr2", "A8");
        brd.placeMine("p2", "A7");
    }
}