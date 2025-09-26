package br.mack.labirinto.core;

public class Board {
    private final char[][] board;
    private Position playerPos;

    public Board(char[][] board, Position start) {
        this.board = board;
        this.playerPos = start;
    }

    public void render() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (i == playerPos.row && j == playerPos.col) System.out.print('P');
                else System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }

    public boolean inBounds(Position p) {
        return p.row >= 0 && p.row < board.length && p.col >= 0 && p.col < board[0].length;
    }

    public char getCell(Position p) {
        if (!inBounds(p)) return '#';
        return board[p.row][p.col];
    }

    public void setCell(Position p, char value) {
        if (inBounds(p)) board[p.row][p.col] = value;
    }

    public Position move(Position current, char cmd) {
        int r = current.row;
        int c = current.col;
        switch (Character.toUpperCase(cmd)) {
            case 'W': r--; break;
            case 'S': r++; break;
            case 'A': c--; break;
            case 'D': c++; break;
            default: break;
        }
        return new Position(r, c);
    }

    public void updatePlayerPos(Position p) {
        this.playerPos = p;
    }

    public Position getPlayerPos() {
        return playerPos;
    }
}
