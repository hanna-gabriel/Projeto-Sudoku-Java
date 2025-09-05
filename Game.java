
package Sudoku;

import java.util.Stack;

public class Game {
    public Board board;
    private Stack<Board> undoStack = new Stack<>();
    private Stack<Board> redoStack = new Stack<>();

    public Game() {
        this.board = new Board();
    }

    public void pushUndo() {
        undoStack.push(board.clone());
        redoStack.clear();
    }

    public boolean doUndo() {
        if (undoStack.isEmpty()) return false;
        redoStack.push(board.clone());
        board = undoStack.pop();
        return true;
    }

    public boolean doRedo() {
        if (redoStack.isEmpty()) return false;
        undoStack.push(board.clone());
        board = redoStack.pop();
        return false;
    }
}

