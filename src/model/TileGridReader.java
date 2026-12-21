package Model;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/** Reads a fixed-size, whitespace-delimited grid from a local text file. */
public final class TileGridReader {
    private TileGridReader() {}

    public static String[][] read(Path input, int rows, int columns) throws IOException {
        if (rows < 1 || columns < 1) {
            throw new IllegalArgumentException("Grid dimensions must be positive.");
        }

        String[][] tiles = new String[rows][columns];
        try (Scanner scanner = new Scanner(Files.newBufferedReader(input, StandardCharsets.UTF_8))) {
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    if (!scanner.hasNext()) {
                        throw new IllegalArgumentException("The grid has too few cells.");
                    }
                    tiles[row][column] = scanner.next();
                }
            }
            if (scanner.hasNext()) {
                throw new IllegalArgumentException("The grid has too many cells.");
            }
        }
        return tiles;
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 3) {
            throw new IllegalArgumentException("Usage: TileGridReader FILE ROWS COLUMNS");
        }

        String[][] grid = read(Path.of(args[0]), Integer.parseInt(args[1]), Integer.parseInt(args[2]));
        for (String[] row : grid) {
            System.out.println(String.join(" ", row));
        }
    }
}
