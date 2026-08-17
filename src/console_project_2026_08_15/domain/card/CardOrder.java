package console_project_2026_08_15.domain.card;

/**
 * 카드 순서
 * 
 * 정렬을 위해 10을 T 로 표현함
 * 
 * 순서는 포커 족보 기반임
 */
public enum CardOrder {
	
	ACE("A",14)
	, KING("K",13)
	, QUEEN("Q",12)
	, JACK("J",11)
	, TEN("T",10)
	, NINE("9",9)
	, EIGHT("8",8)
	, SEVEN("7",7)
	, SIX("6",6)
	, FIVE("5",5)
	, FOUR("4",4)
	, THREE("3",3)
	, TWO("2",2)
	;
	
	private final String symbol;
	private final int order;
	
	CardOrder(String symbol, int order){
		this.symbol = symbol;
		this.order = order;
	}
	
	public String getSymbol() {
		return this.symbol;
	}
	
	public int getOrder() {
		return this.order;
	}
}
