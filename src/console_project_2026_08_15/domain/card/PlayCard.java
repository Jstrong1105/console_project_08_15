package console_project_2026_08_15.domain.card;

/**
 * 불변 상태인 카드와
 * 가변 상태인 오픈 여부를 가진 클래스
 * 오픈 여부만 관심 사항이다.
 */
public class PlayCard {
	
	private final Card card;
	private boolean open;
	
	public PlayCard(Card card) {
		this.card = card;
		this.open = false;
	}
	
	public void openCard() {
		this.open = true;
	}
	
	public void hiddenCard() {
		this.open = false;
	}
	
	public Card getCard() {
		return this.card;
	}
	
	public CardView toView() {
		return new CardView(card, open);
	}
}
