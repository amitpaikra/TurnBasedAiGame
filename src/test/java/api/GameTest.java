package api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Scanner;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import game.Board;
import game.Cell;
import game.Move;
import game.Player;

public class GameTest {
	
	GameEngine gameEngine;
	RuleEngine ruleEngine;
	AiPlayer aiEngine;
	
	@BeforeEach
	void setup() {
		
		gameEngine = new GameEngine();
		ruleEngine = new RuleEngine();
		aiEngine = new AiPlayer();
		
	}
	
	
	@Test
	void checkForRowWin() {
		Board board =  gameEngine.start("TicTacToe");

		Player human = new Player("X");
		Player computer = new Player("O");
		System.out.println("Game : Human->" + human + ", Computer" + computer);
		int[][] moves = new int[][] {{2, 0}, {2, 1}, {2, 2}};

		int next = 0;
		while (!ruleEngine.getState(board).isOver()) {
			System.out.println(board.toString());
			System.out.println("Make your move!");
			int row = moves[next][0];
			int col = moves[next][1];
			++next;
			Move move = new Move(new Cell(row, col), human);
			gameEngine.move(board, move);

			if (!ruleEngine.getState(board).isOver()) {
				Move oppoMove = aiEngine.suggestMove(computer, board);
				gameEngine.move(board, oppoMove);
			}
		}

//		System.out.println("winner : " + ruleEngine.getState(board));
		assertTrue(ruleEngine.getState(board).isOver());
		assertEquals(ruleEngine.getState(board).player(), "X");
		
	}
	
	
	@Test
	void checkForColWin() {
		Board board =  gameEngine.start("TicTacToe");
		int[][] moves = new int[][] {{0, 0}, {1, 0}, {2, 0}};
		playGame(board, moves);
		assertTrue(ruleEngine.getState(board).isOver());
		assertEquals(ruleEngine.getState(board).player(), "X");
		
	}
	
	
	@Test
	void checkForDiagWin() {
		Board board =  gameEngine.start("TicTacToe");
		int[][] moves = new int[][] {{0, 0}, {1, 1}, {2, 2}};
		playGame(board, moves);
		assertTrue(ruleEngine.getState(board).isOver());
		assertEquals(ruleEngine.getState(board).player(), "X");
		
	}
	
	@Test
	void checkForRevDiagWin() {
		Board board =  gameEngine.start("TicTacToe");
		int[][] moves = new int[][] {{0, 2}, {1, 1}, {2, 0}};
		playGame(board, moves);
		assertTrue(ruleEngine.getState(board).isOver());
		assertEquals(ruleEngine.getState(board).player(), "X");
		
	}
	
	void playGame(Board board, int[][] moves) {
		

		Player human = new Player("X");
		Player computer = new Player("O");
		System.out.println("Game : Human->" + human + ", Computer" + computer);
		
		int next = 0;
		while (!ruleEngine.getState(board).isOver()) {
			System.out.println(board.toString());
			System.out.println("Make your move!");
			int row = moves[next][0];
			int col = moves[next][1];
			++next;
			Move move = new Move(new Cell(row, col), human);
			gameEngine.move(board, move);

			if (!ruleEngine.getState(board).isOver()) {
				Move oppoMove = aiEngine.suggestMove(computer, board);
				gameEngine.move(board, oppoMove);
			}
		}

	}
	
	
	
}
