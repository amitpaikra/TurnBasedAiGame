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
	
	public Player flip() {
		if (symbol == null)
			return null;
		return new Player(symbol.equals("X") ? "O" : "X");
	}
	
}