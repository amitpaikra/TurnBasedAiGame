package api;

import boards.TicTacToe;
import game.Board;
import game.Cell;
import game.GameState;
import game.Move;
import game.Player;

public class AiPlayer {

	public Move suggestMove(Player player, Board board) {
		if (board instanceof TicTacToe) {
			TicTacToe board1 = (TicTacToe)board;
			Move move = null;
			if (isStarting(board1, 2)) {
				move = getBasicMove(player, board1);
			}
			else {
				move = getSmartMove(player, board1);
			}

			if (move == null)
				throw new IllegalStateException();
			return move;
		}

		throw new IllegalArgumentException();
	}
	
	public boolean isStarting(TicTacToe board, int threshold) {
		
		int count = 0;
		for (int i = 0; i < 3; ++i) {
			for (int j = 0; j < 3; ++j) {
				if (board.getSymbol(i, j) != null) {
					++count;
				}
			}
		}
		
		return count < threshold;
		
	}
	
	public Move getBasicMove(Player player, TicTacToe board) {

		for (int i = 0; i < 3; ++i) {
			for (int j = 0; j < 3; ++j) {
				if (((TicTacToe)board).getSymbol(i,j) == null) {
					return new Move(new Cell(i, j), player);
				}
			}
		}
		
		return null;
	}
	
	public Move getSmartMove(Player player, TicTacToe board) {
		
		RuleEngine ruleEngine = new RuleEngine();
		
		//winner move
		for (int i = 0; i < 3; ++i) {
			for (int j = 0; j < 3; ++j) {
				if (board.getSymbol(i,j) == null) {
					Move move = new Move(new Cell(i, j), player);
					TicTacToe boardCopy = (TicTacToe)board.copy();
					boardCopy.move(move);
					if (ruleEngine.getState(boardCopy).isOver()) {
						return move;
					}
				}
			}
		}
		
		//defensive
		for (int i = 0; i < 3; ++i) {
			for (int j = 0; j < 3; ++j) {
				if (board.getSymbol(i,j) == null) {
					Move move = new Move(new Cell(i, j), player.flip());
					TicTacToe boardCopy = (TicTacToe)board.copy();
					boardCopy.move(move);
					if (ruleEngine.getState(board).isOver()) {
						return new Move(new Cell(i, j), player);
					}
				}
			}
		}
		
		return getBasicMove(player, board);
	}
	
}
