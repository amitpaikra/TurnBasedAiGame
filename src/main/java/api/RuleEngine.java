package api;

import boards.TicTacToe;
import game.Board;
import game.GameState;

public class RuleEngine {

	public GameState getState(Board board) {

		if (board instanceof TicTacToe) {
			final TicTacToe inputBoard = (TicTacToe)board;
			boolean rowComplete = true;
			String firstChar = null;
			for (int i = 0; i < 3; ++i) {
				firstChar = inputBoard.getSymbol(i, 0);
				rowComplete = firstChar != null;
				if (firstChar != null) {
					for (int j = 1; j < 3; ++j) {
						if (!firstChar.equals(inputBoard.getSymbol(i,j))) {
							rowComplete = false;
						}
					}
				}
				if (rowComplete) {
					break;
				}
			}

			if (rowComplete) {
				return new GameState(true, firstChar);
			}


			boolean colComplete = true;
			for (int i = 0; i < 3; ++i) {
				firstChar = inputBoard.getSymbol(0,i);
				colComplete = firstChar != null;
				if (firstChar != null) {
					for (int j = 1; j < 3; ++j) {
						if (!firstChar.equals(inputBoard.getSymbol(j,i))) {
							colComplete = false;
						}
					}
				}
				if (colComplete) {
					break;
				}
			}

			if (colComplete) {
				return new GameState(true, firstChar);
			}


			firstChar = inputBoard.getSymbol(0,0);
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
