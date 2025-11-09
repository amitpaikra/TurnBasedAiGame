package game;

public class Player {
	
	final String symbol;
	
	public Player(String symbol) {
		this.symbol = symbol;
	}
	
	public String getSymbol() {
		return this.symbol;
	}

	@Override
	public String toString() {
		return "Player [symbol=" + symbol + "]";
	}
	
}