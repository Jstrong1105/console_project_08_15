package console_project_2026_08_15.domain.card;

import java.util.Objects;

public record CardView(Card card, boolean open) {
	public CardView{
		Objects.requireNonNull(card);
	}
}
