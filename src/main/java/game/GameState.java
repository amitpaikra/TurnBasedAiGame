package game;

public class GameState {
	boolean isOver;
	String player;
	
	public GameState(boolean isOver, String player) {
		this.isOver = isOver;
		this.player = player;
	}
	
	
	public boolean isOver() {
		return this.isOver;
	}
	
	public String player() {
		return this.player;
	}

	@Override
	public String toString() {
		return "GameResult [isOver=" + isOver + ", player=" + player + "]";
	}
	
}
