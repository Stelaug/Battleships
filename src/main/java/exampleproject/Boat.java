package exampleproject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Boat implements BoatInterface, Serializable{

    private List<Square> takenSquares = new ArrayList<>();


    @Override
    public void takeHit(Square sqr) {
        takenSquares.remove(sqr);
    }

    public Boat(int length, List<Square> takenSquares, String player){
        if (2>length || length>5) {
            throw new IllegalArgumentException("Boat cannot be a length less then 2 or more than 5");
        }
        if (!(length == takenSquares.size())) {
            throw new IllegalArgumentException("Length and amount of taken squares must be the same");
        }
        this.takenSquares = takenSquares;
        for (Square square : takenSquares) {
            square.occupySquare(player);
        }
    }

    public Boat() {}

    public List<Square> getSquares() {
        return this.takenSquares;
    }

    @Override
    public String toString() {
        return ""+takenSquares;
    }
}
