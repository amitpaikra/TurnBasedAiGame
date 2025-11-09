package game;

public class Move {
	Player player;
	Cell cell;
	
	public Move (Cell cell, Player player) {
		this.cell = cell;
		this.player = player;
	}
	
	public Cell getCell() {
		return cell;
	}
	
	public Player player() {
		return this.player;
	}

	@Override
	public String toString() {
		return "Move [cell=" + cell + "]";
	}
	
	
}

