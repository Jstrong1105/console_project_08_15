package console_project_2026_08_15.domain.card;

/**
 * 카드가 가지는 모양
 */
public enum CardSuit {
	SPADE(CardColor.BLACK, "♠")
	, DIAMOND(CardColor.RED, "◆")
	, HEART(CardColor.RED, "♥")
	, CLUB(CardColor.BLACK, "♣")
	;
	
	private final CardColor color;
	private final String symbol;
	
	CardSuit(CardColor color, String symbol){
		this.color = color;
		this.symbol = symbol;
	}
	
	public CardColor getColor() {
		return this.color;
	}
	
	public String getSymbol() {
		return this.symbol;
	}
}
