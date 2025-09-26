package br.mack.labirinto.io;

import br.mack.labirinto.core.Position;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MapLoader {

    public static class MapData {
        public final char[][] board;
        public final Position startPosition;
        public final int stackCapacity;

        public MapData(char[][] board, Position startPosition, int stackCapacity) {
            this.board = board;
            this.startPosition = startPosition;
            this.stackCapacity = stackCapacity;
        }
    }

    public static MapData load(String path) throws Exception {
        List<String> lines = Files.readAllLines(Path.of(path));
        List<String> cleaned = new ArrayList<>();
        for (String l : lines) {
            String trimmed = l.strip();
            if (trimmed.isEmpty()) continue;
            if (trimmed.startsWith(";")) continue; // comentário
            cleaned.add(trimmed);
        }
        if (cleaned.isEmpty()) throw new IllegalArgumentException("Mapa vazio");

        String header = cleaned.get(0);
        String[] parts = header.split("\\s+");
        if (parts.length < 3) {
            throw new IllegalArgumentException("Cabeçalho inválido no mapa. Esperado: <rows> <cols> <stackCapacity>");
        }
        int rows = Integer.parseInt(parts[0]);
        int cols = Integer.parseInt(parts[1]);
        int cap = Integer.parseInt(parts[2]);

        if (cleaned.size() - 1 < rows) {
            throw new IllegalArgumentException("Número de linhas do mapa menor que o informado no cabeçalho.");
        }

        char[][] board = new char[rows][cols];
        Position start = null;
        for (int i = 0; i < rows; i++) {
            String line = cleaned.get(1 + i);
            if (line.length() != cols) {
                throw new IllegalArgumentException("Linha " + (i+1) + " tem comprimento diferente de cols.");
            }
            for (int j = 0; j < cols; j++) {
                char c = line.charAt(j);
                board[i][j] = c;
                if (c == 'S' || c == 's') {
                    start = new Position(i, j);
                    // Consideramos 'S' como start
                }
            }
        }
        if (start == null) {
            throw new IllegalArgumentException("Posição inicial 'S' não encontrada no mapa.");
        }
        return new MapData(board, start, cap);
    }
}
