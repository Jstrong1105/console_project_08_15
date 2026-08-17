package console_project_2026_08_15.domain.card;

import java.util.Objects;

/**
 * 카드 한장
 */
public record Card(CardSuit suit, CardOrder order) {
	public Card{
		Objects.requireNonNull(suit);
		Objects.requireNonNull(order);
	}
}
