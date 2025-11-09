package api;

import java.util.function.BiFunction;
import java.util.function.Function;

import boards.TicTacToe;
import game.Board;
import game.GameState;

public class RuleEngine {

	private GameState hasWon(BiFunction<Integer, Integer, String> getNext) {
		
		for (int i = 0; i < 3; ++i) {
				boolean complete = true;
				for (int j = 0; j < 3; ++j) {
					
					if ( getNext.apply(i, 0) == null || getNext.apply(i, j) == null || !getNext.apply(i, 0).equals(getNext.apply(i, j))) {
						complete = false;
					}
				}
				if (complete)
					return new GameState(complete, getNext.apply(i, 0));
		}
		return new GameState(false, "-");
	}
	
	
	public GameState getState(Board board) {
		
		if (board instanceof TicTacToe) {
			final TicTacToe inputBoard = (TicTacToe)board;
			
			
			
			BiFunction<Integer, Integer, String> getNextRow = (i, j) -> inputBoard.getSymbol(i, j);
			BiFunction<Integer, Integer, String> getNextCol = (i, j) -> inputBoard.getSymbol(j, i);
			
			GameState rowGameState = hasWon(getNextRow);
			if (rowGameState.isOver()) {
				return rowGameState;
			}
			
			GameState colGameState = hasWon(getNextCol);
			if (colGameState.isOver()) {
				return colGameState;
			}


			String firstChar = inputBoard.getSymbol(0,0);
			boolean diaComplete = firstChar != null;
			if (firstChar != null) {
				for (int i = 1; i < 3; ++i) {
					if (!firstChar.equals(inputBoard.getSymbol(i,i))) {
						diaComplete = false;
						break;
					}
				}
			}

			if (diaComplete) {
				return new GameState(true, firstChar);
			}

			firstChar = inputBoard.getSymbol(0,2);
			boolean revDiaComplete = firstChar != null;
			if (firstChar != null) {
				for (int i = 0; i < 3; ++i) {
					if (!firstChar.equals(inputBoard.getSymbol(i,2-i))) {
						revDiaComplete = false;
						break;
					}
				}
			}

			if (revDiaComplete) {
				return new GameState(true, firstChar);
			}

			int filled = 0;
			for (int i = 0; i < 3; ++i) {
				for (int j = 0; j < 3; ++j) {
					if (((TicTacToe)board).getSymbol(i,j) != null) {
						filled++;
						break;
					}
				}
			} 

			if (filled == 9) {
				return new GameState(true, "-");
			}

			return new GameState(false, "-");

		}
		return new GameState(false, "-");
	}
}
