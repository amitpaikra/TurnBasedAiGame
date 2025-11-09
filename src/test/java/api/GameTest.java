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
	
	@BeforeEach
	void setup() {
		
		gameEngine = new GameEngine();
		ruleEngine = new RuleEngine();
		
	}
	
	
	@Test
	void checkForRowWin() {
		Board board =  gameEngine.start("TicTacToe");
		int[][] firstPlayerMoves = {{2, 0}, {2, 1}, {2, 2}};
		int[][] secondPlayerMoves  = {{0, 0}, {0, 1}, {0, 2}};
		playGame(board, firstPlayerMoves, secondPlayerMoves);
		
		assertTrue(ruleEngine.getState(board).isOver());
		assertEquals(ruleEngine.getState(board).player(), "X");
		
	}
	
	
	@Test
	void checkForColWin() {
		Board board =  gameEngine.start("TicTacToe");
		int[][] firstPlayerMoves = {{2, 2}, {1, 2}, {0, 2}};
		int[][] secondPlayerMoves  = {{0, 0}, {0, 1}, {1, 0}};
		playGame(board, firstPlayerMoves, secondPlayerMoves);
		assertTrue(ruleEngine.getState(board).isOver());
		assertEquals(ruleEngine.getState(board).player(), "X");
		
	}
	
	
	@Test
	void checkForDiagWin() {
		Board board =  gameEngine.start("TicTacToe");
		int[][] firstPlayerMoves = {{0, 0}, {1, 1}, {2, 0}};
		int[][] secondPlayerMoves  = {{0, 1}, {1, 0}, {0, 2}};
		playGame(board, firstPlayerMoves, secondPlayerMoves);
		assertTrue(ruleEngine.getState(board).isOver());
		assertEquals(ruleEngine.getState(board).player(), "X");
		
	}
	
	@Test
	void checkForRevDiagWin() {
		Board board =  gameEngine.start("TicTacToe");
		int[][] firstPlayerMoves = {{0, 2}, {1, 1}, {2, 0}};
		int[][] secondPlayerMoves  = {{0, 0}, {0, 1}, {1, 0}};
		playGame(board, firstPlayerMoves, secondPlayerMoves);
		assertTrue(ruleEngine.getState(board).isOver());
		assertEquals(ruleEngine.getState(board).player(), "X");
		
	}
	
	void playGame(Board board, int[][] firstPlayerMoves, int[][] secondPlayerMoves) {
		

		Player human = new Player("X");
		Player computer = new Player("O");
		System.out.println("Game : Human->" + human + ", Computer" + computer);
		
		int next = 0;
		while (!ruleEngine.getState(board).isOver()) {
			System.out.println(board.toString());
			System.out.println("Make your move!");
			int row = firstPlayerMoves[next][0];
			int col = firstPlayerMoves[next][1];
			Move move = new Move(new Cell(row, col), human);
			gameEngine.move(board, move);

			if (!ruleEngine.getState(board).isOver()) {
				int sRow = secondPlayerMoves[next][0];
				int sCol = secondPlayerMoves[next][1];
				Move oppoMove = new Move(new Cell(sRow, sCol), human);
				gameEngine.move(board, oppoMove);
			}
			++next;
		}
		System.out.println(board.toString());

	}
	
	
	
}
