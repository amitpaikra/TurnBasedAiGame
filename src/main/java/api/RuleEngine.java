package api;

import java.util.function.BiFunction;
import java.util.function.Function;

import boards.TicTacToe;
import game.Board;
import game.GameState;

public class RuleEngine {

	private GameState hasWon(BiFunction<Integer, Integer, String> getNext) {
		
		for (int i = 0; i < 3; ++i) {
				final int ii = i;
				Function<Integer, String> traversal = j -> getNext.apply(ii, j);
				GameState traversalGameState = hasWonDiag(traversal);
				if (traversalGameState.isOver())
						return traversalGameState;
		}
		return new GameState(false, "-");
	}
	
	private GameState hasWonDiag(Function<Integer, String> getNext) {

			for (int i = 0; i < 3; ++i) {
				if (getNext.apply(i) == null ||  !getNext.apply(0).equals(getNext.apply(i))) {
					return new GameState(false, "-");
				}
			}

		return new GameState(true, getNext.apply(0));
	}
	
	public GameState getState(Board board) {
		
		if (board instanceof TicTacToe) {
			final TicTacToe inputBoard = (TicTacToe)board;
			
			GameState rowGameState = hasWon((i, j) -> inputBoard.getSymbol(i, j));
			if (rowGameState.isOver()) {
				return rowGameState;
			}
			
			GameState colGameState = hasWon((i, j) -> inputBoard.getSymbol(j, i));
			if (colGameState.isOver()) {
				return colGameState;
			}

			GameState diaGameState = hasWonDiag(i -> inputBoard.getSymbol(i, i));
			if (diaGameState.isOver()) {
				return diaGameState;
			}
			
			GameState revDiaGameState = hasWonDiag( i -> inputBoard.getSymbol(i, 2-i));
			
			if (revDiaGameState.isOver()) {
				return revDiaGameState;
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
