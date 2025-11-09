package api;

import java.util.Scanner;

import game.Board;
import game.Cell;
import game.Move;
import game.Player;

public class App {

	public static void main(String[] args) {
		
		
		GameEngine gameEngine = new GameEngine();
		AiPlayer aiEngine = new AiPlayer();
		RuleEngine ruleEngine = new RuleEngine();
		
		Board board =  gameEngine.start("TicTacToe");

		Player human = new Player("X");
		Player computer = new Player("O");
		System.out.println("Game : Human->" + human + ", Computer" + computer);
		try (Scanner scan = new Scanner(System.in)) {
			while (!ruleEngine.getState(board).isOver()) {
				System.out.println(board.toString());
				System.out.println("Make your move!");
				int row = scan.nextInt();
				int col = scan.nextInt();
				Move move = new Move(new Cell(row, col), human);
				gameEngine.move(board, move);

				if (!ruleEngine.getState(board).isOver()) {
					Move oppoMove = aiEngine.suggestMove(computer, board);
					gameEngine.move(board, oppoMove);
				}
			}
		}

		System.out.println("winner : " + ruleEngine.getState(board));
		
		
		
	}
}
