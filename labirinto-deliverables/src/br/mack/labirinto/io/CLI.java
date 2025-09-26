package br.mack.labirinto.io;

import java.util.Scanner;

public class CLI {
    private static final Scanner scanner = new Scanner(System.in);

    // retorna o primeiro char válido do input
    public static char getCommand() {
        String line = scanner.nextLine();
        if (line == null || line.isEmpty()) return '\0';
        return line.trim().charAt(0);
    }
}
