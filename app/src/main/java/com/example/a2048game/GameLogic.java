package com.example.a2048game;


import java.util.Random;

import java.util.Random;

/**
 * Lógica del juego 2048.
 * Maneja el tablero, movimientos y generación de nuevas fichas.
 */
public class GameLogic {
    private Tile[][] board;
    private Random random;

    public GameLogic() {
        board = new Tile[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                board[i][j] = new Tile();
            }
        }
        random = new Random();
        addRandomTile();
        addRandomTile();
    }

    public Tile getTile(int row, int col) {
        return board[row][col];
    }

    private void addRandomTile() {
        int r, c;
        do {
            r = random.nextInt(4);
            c = random.nextInt(4);
        } while (!board[r][c].isEmpty());
        board[r][c].setValue(random.nextDouble() < 0.9 ? 2 : 4);
    }

    public void moveLeft() {
        for (int i = 0; i < 4; i++) {
            Tile[] row = board[i];
            row = compress(row);
            row = merge(row);
            row = compress(row);
            board[i] = row;
        }
        addRandomTile();
    }

    public void moveRight() {
        for (int i = 0; i < 4; i++) {
            Tile[] row = reverse(board[i]);
            row = compress(row);
            row = merge(row);
            row = compress(row);
            board[i] = reverse(row);
        }
        addRandomTile();
    }

    public void moveUp() {
        for (int j = 0; j < 4; j++) {
            Tile[] col = new Tile[4];
            for (int i = 0; i < 4; i++) col[i] = board[i][j];
            col = compress(col);
            col = merge(col);
            col = compress(col);
            for (int i = 0; i < 4; i++) board[i][j] = col[i];
        }
        addRandomTile();
    }

    public void moveDown() {
        for (int j = 0; j < 4; j++) {
            Tile[] col = new Tile[4];
            for (int i = 0; i < 4; i++) col[i] = board[i][j];
            col = reverse(col);
            col = compress(col);
            col = merge(col);
            col = compress(col);
            col = reverse(col);
            for (int i = 0; i < 4; i++) board[i][j] = col[i];
        }
        addRandomTile();
    }

    private Tile[] compress(Tile[] row) {
        Tile[] newRow = new Tile[4];
        for (int i = 0; i < 4; i++) newRow[i] = new Tile();
        int index = 0;
        for (Tile t : row) {
            if (!t.isEmpty()) {
                newRow[index++].setValue(t.getValue());
            }
        }
        return newRow;
    }

    private Tile[] merge(Tile[] row) {
        for (int i = 0; i < 3; i++) {
            if (!row[i].isEmpty() && row[i].getValue() == row[i + 1].getValue()) {
                row[i].setValue(row[i].getValue() * 2);
                row[i + 1].setValue(0);
            }
        }
        return row;
    }

    private Tile[] reverse(Tile[] row) {
        Tile[] newRow = new Tile[4];
        for (int i = 0; i < 4; i++) {
            newRow[i] = new Tile(row[3 - i].getValue());
        }
        return newRow;
    }
}
