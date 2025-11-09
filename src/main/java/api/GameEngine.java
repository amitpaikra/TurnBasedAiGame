package api;

import boards.TicTacToe;
import game.Board;
import game.Cell;
import game.GameState;
import game.Move;
import game.Player;

public class GameEngine {


	public static void main(String[] args) {
		
	}
	
	public Board start(String type) {
		
		if (type.equals("TicTacToe")) {
			return new TicTacToe();
		}
		
		throw new IllegalArgumentException();
	}
	
	public void move(Board board, Move move) {
		
		if (board instanceof TicTacToe) {
			board.move(move);
			return;
		}
		
		throw new IllegalArgumentException();
	}	
	
	
	
	
}
