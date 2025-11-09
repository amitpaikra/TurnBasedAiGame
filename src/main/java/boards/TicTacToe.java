package boards;

import game.Board;
import game.Cell;
import game.Move;

public class TicTacToe implements Board {
	private String[][] board  = new String[3][3];
	
	public String getSymbol(int row, int col) {
		return board[row][col];
	}
	
	public void setCell(Cell cell, String player) {
		if (board[cell.getRow()][cell.getCol()] == null) {
			board[cell.getRow()][cell.getCol()] = player;
		}
		else {
			throw new IllegalArgumentException();
		}
	}
	
	@Override
	public String toString() {
		
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < 3; ++i) {
			for (int j = 0; j < 3; ++j) {
				sb.append(board[i][j] == null ? "_" : board[i][j]);
			}
			sb.append("\n");
		}
		
		return sb.toString();
	}

	@Override
	public void move(Move move) {
		setCell(move.getCell(), move.player().getSymbol());
	}

	@Override
	public Board copy() {
		TicTacToe b =  new TicTacToe();
		for (int i = 0; i < 3; ++i) {
			for (int j = 0; j < 3; ++j) {
				b.board[i][j] = board[i][j];
			}
		}
		return b;
	}
	
}