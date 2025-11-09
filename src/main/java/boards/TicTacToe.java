package boards;

import game.Board;
import game.Cell;
import game.Move;

public class TicTacToe extends Board {
	String[][] board  = new String[3][3];
	
	public String getCells(int row, int col) {
		return board[row][col];
	}
	
	public void setCell(Cell cell, String player) {
		board[cell.getRow()][cell.getCol()] = player;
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
}