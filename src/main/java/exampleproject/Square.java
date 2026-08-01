package exampleproject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Square implements Serializable{
    private String id;
    private List<String> players = new ArrayList<>();

    public Square(String id) {
        if (id.strip().isEmpty()) {
            throw new IllegalArgumentException("Id of square is empty");
        }
        this.id = id;
    }

    public String getId() {
        return this.id;
    }

    public List<String> getPlayers() {
        return new ArrayList<>(players);
    }

    public void occupySquare(String player) {
        if (player.strip().isEmpty()) {
            throw new IllegalArgumentException("Player cannot be empty (occupySquare)");
        }
        if (players.contains(player)) {
            throw new IllegalStateException("Player " + player + " is already in squares players (occupySquare)");
        }
        players.add(player);
    }

    public void removePlayer(String player) {
        if (!players.contains(player)) {
            throw new IllegalStateException("Player is not in squares players");
        }
        this.players.remove(player);
    }
    @Override
    public String toString() {
        return id;
    }

}