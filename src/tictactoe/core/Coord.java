package tictactoe.core;

import tictactoe.util.ValidationUtils;
import java.util.Objects;
import static tictactoe.core.Board.SIZE;

public record Coord(int i, int j) {

    public Coord {
        ValidationUtils.require(i >= 0 && i < SIZE, "i is out of range");
        ValidationUtils.require(j >= 0 && j < SIZE, "j is out of range");
    }

    public static Coord parse(String text) {
        Objects.requireNonNull(text);

        String[] tokens = text.split(","); // o metodo split faz uma divisão no texto

        if (tokens.length != 2) {
            throw new IllegalArgumentException("Invalid format!");
        }

        try {
            return new Coord(Integer.parseInt(tokens[0]), Integer.parseInt(tokens[1]));
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("Invalid Number!");
        }
    }
}
