package console_project_2026_08_15.domain.card;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DefaultCardDeckTest {
	
	private static final long SEED = 1105L;

	private DefaultCardDeck cardDeck;
	
	@BeforeEach
	void init() {
		cardDeck = new DefaultCardDeck(new Random(SEED));
	}
	
	@Test
	void cardDeck_첫번째카드_두번째카드() {
		PlayCard card = cardDeck.drawCard();
		assertEquals(CardSuit.SPADE, card.getCard().suit());
		assertEquals(CardOrder.JACK, card.getCard().order());
		card = cardDeck.drawCard();
		assertEquals(CardSuit.SPADE, card.getCard().suit());
		assertTrue(card.getCard().order() == CardOrder.NINE);
		assertEquals(CardOrder.NINE, card.getCard().order());
	}
	
	@Test
	void cardDeck_중복여부() {
		List<PlayCard> cards = new ArrayList<>();
		
		for(int i = 0; i < 52; i++) {
			cards.add(cardDeck.drawCard());
		}
		
		assertEquals(52L, cards.stream().distinct().count());
	}
	
	@Test
	void cardDeck_53장_뽑기() {
		IllegalStateException e = assertThrows(IllegalStateException.class, () -> {
			for(int i = 0; i < 53; i++) {
				cardDeck.drawCard();
			}
		});
		assertEquals(DefaultCardDeck.EMPTY_DECK, e.getMessage());
	}
	
	@Test
	void cardDeck_50장_뽑고_reset_50장_뽑기() {
		assertDoesNotThrow(() -> {
			for(int i = 0; i < 50; i++) {
				cardDeck.drawCard();
			}
		});
		cardDeck.reset();
		assertDoesNotThrow(() -> {
			for(int i = 0; i < 50; i++) {
				cardDeck.drawCard();
			}
		});
	}
}