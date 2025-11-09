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
				for (int i = 0; i < 3; ++i) {
					for (int j = 0; j < 3; ++j) {
						if (((TicTacToe)board).getCells(i,j) == null) {
							return new Move(new Cell(i, j), player);
						}
					}
				}

			throw new IllegalStateException();
		}

		throw new IllegalArgumentException();
	}
	
}
