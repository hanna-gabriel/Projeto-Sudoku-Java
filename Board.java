
package Sudoku;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private int[][] grid = new int[9][9];
    private boolean[][] fixed = new boolean[9][9];

    public boolean inBounds(int r, int c) {
        return r >= 0 && r < 9 && c >= 0 && c < 9;
    }

    public boolean isFixed(int r, int c) {
        return fixed[r][c];
    }

    public boolean isEmpty(int r, int c) {
        return grid[r][c] == 0;
    }

    public void set(int r, int c, int v) {
        grid[r][c] = v;
    }

    public void clear(int r, int c) {
        grid[r][c] = 0;
    }

    public boolean isComplete() {
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++)
                if (grid[r][c] == 0) return false;
        return true;
    }

    public boolean isFullyValid() {
        // Checa linhas
        for (int r = 0; r < 9; r++) {
            boolean[] seen = new boolean[10];
            for (int c = 0; c < 9; c++) {
                int v = grid[r][c];
                if (v != 0 && seen[v]) return false;
                if (v != 0) seen[v] = true;
            }
        }
        // Checa colunas
        for (int c = 0; c < 9; c++) {
            boolean[] seen = new boolean[10];
            for (int r = 0; r < 9; r++) {
                int v = grid[r][c];
                if (v != 0 && seen[v]) return false;
                if (v != 0) seen[v] = true;
            }
        }
        // Checa quadrantes
        for (int br = 0; br < 3; br++) {
            for (int bc = 0; bc < 3; bc++) {
                boolean[] seen = new boolean[10];
                for (int r = br * 3; r < br * 3 + 3; r++) {
                    for (int c = bc * 3; c < bc * 3 + 3; c++) {
                        int v = grid[r][c];
                        if (v != 0 && seen[v]) return false;
                        if (v != 0) seen[v] = true;
                    }
                }
            }
        }
        return true;
    }

    public List<Integer> candidates(int r, int c) {
        List<Integer> list = new ArrayList<>();
        if (!isEmpty(r, c)) return list;

        for (int v = 1; v <= 9; v++) {
            grid[r][c] = v;
            if (isFullyValid()) list.add(v);
            grid[r][c] = 0;
        }
        return list;
    }

    public String render() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < 9; r++) {
            if (r % 3 == 0) sb.append("+-------+-------+-------+\n");
            for (int c = 0; c < 9; c++) {
                if (c % 3 == 0) sb.append("| ");
                sb.append(grid[r][c] == 0 ? ". " : grid[r][c] + " ");
            }
            sb.append("|\n");
        }
        sb.append("+-------+-------+-------+\n");
        return sb.toString();
    }

    @Override
    public Board clone() {
        Board b = new Board();
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++) {
                b.grid[r][c] = this.grid[r][c];
                b.fixed[r][c] = this.fixed[r][c];
            }
        return b;
    }
} 

