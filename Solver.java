
package Sudoku;

public class Solver {
    public static boolean solve(Board board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board.isEmpty(r, c)) {
                    for (int v = 1; v <= 9; v++) {
                        board.set(r, c, v);
                        if (board.isFullyValid() && solve(board)) {
                            return true;
                        }
                        board.clear(r, c);
                    }
                    return false;
                }
            }
        }
        return false;
    
   }
}

