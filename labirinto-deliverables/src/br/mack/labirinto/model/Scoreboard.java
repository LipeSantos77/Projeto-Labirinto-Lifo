package br.mack.labirinto.model;

import br.mack.labirinto.util.Sorts;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;

public class Scoreboard {
    private ScoreEntry[] scores;
    private int size = 0;

    public Scoreboard(int capacity) {
        this.scores = new ScoreEntry[Math.max(4, capacity)];
    }

    public void addScore(ScoreEntry entry) {
        if (size == scores.length) expand();
        scores[size++] = entry;
    }

    private void expand() {
        ScoreEntry[] tmp = new ScoreEntry[scores.length * 2];
        System.arraycopy(scores, 0, tmp, 0, scores.length);
        scores = tmp;
    }

    public void sortByScore() {
        if (size <= 50) Sorts.insertionSortByScore(scores, size);
        else Sorts.quickSortByScore(scores, 0, size - 1);
    }

    public void sortByName() {
        Sorts.insertionSortByName(scores, size);
    }

    public int binarySearchByName(String name) {
        // requires sorted by name
        return Sorts.binarySearchByName(scores, size, name);
    }

    public ScoreEntry[] getArrayCopy() {
        ScoreEntry[] copy = new ScoreEntry[size];
        System.arraycopy(scores, 0, copy, 0, size);
        return copy;
    }

    public int size() { return size; }

    public void printTop(int n) {
        int limit = Math.min(n, size);
        System.out.println("=== Top " + limit + " ===");
        for (int i = 0; i < limit; i++) {
            System.out.println((i + 1) + ". " + scores[i]);
        }
    }

    // CSV persistence format: name,score
    public void saveToCsv(Path p) throws Exception {
        try (BufferedWriter bw = Files.newBufferedWriter(p)) {
            for (int i = 0; i < size; i++) {
                bw.write(escape(scores[i].getPlayerName()) + "," + scores[i].getScore());
                bw.newLine();
            }
        }
    }

    public void loadFromCsv(Path p) throws Exception {
        if (!Files.exists(p)) return;
        try (BufferedReader br = Files.newBufferedReader(p)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",", 2);
                String name = unescape(parts[0]);
                int sc = Integer.parseInt(parts[1]);
                addScore(new ScoreEntry(name, sc));
            }
        }
    }

    private static String escape(String s) {
        return s.replace("\"", "\"\"");
    }

    private static String unescape(String s) {
        return s.replace("\"\"", "\"");
    }
}
