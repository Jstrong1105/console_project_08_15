package console_project_2026_08_15.domain.game.poker;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import console_project_2026_08_15.domain.card.Card;
import console_project_2026_08_15.domain.card.CardOrder;
import console_project_2026_08_15.domain.card.CardSuit;

class DefaultHandEvaluatorTest {
	
	private DefaultHandEvaluator evaluator;
	
	private List<Card> cards; 
	
	void add(CardSuit suit, CardOrder rank) {
		cards.add(new Card(suit,rank));
	}
	
	@BeforeEach
	void 초기화() {
		evaluator = new DefaultHandEvaluator();
		cards = new ArrayList<>();
	}
	
	@Test
	void 유효하지않은카드판독() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> evaluator.evaluate(cards));
		assertEquals(DefaultHandEvaluator.NOT_VALID_CARDS, e.getMessage());
		add(CardSuit.SPADE, CardOrder.ACE);
		add(CardSuit.SPADE, CardOrder.EIGHT);
		add(CardSuit.SPADE, CardOrder.FIVE);
		add(CardSuit.SPADE, CardOrder.JACK);
		e = assertThrows(IllegalArgumentException.class, () -> evaluator.evaluate(cards));
		assertEquals(DefaultHandEvaluator.NOT_VALID_CARDS, e.getMessage());
	}
	
	@Test
	void 로얄스트레이트플러시() {
		add(CardSuit.SPADE, CardOrder.ACE);
		add(CardSuit.SPADE, CardOrder.KING);
		add(CardSuit.SPADE, CardOrder.QUEEN);
		add(CardSuit.SPADE, CardOrder.JACK);
		add(CardSuit.SPADE, CardOrder.TEN);

		assertEquals(new HandResult(HandRank.ROYAL_FLUSH, List.of(CardOrder.ACE))
					, evaluator.evaluate(cards));
	}
	
	@Test
	void 스트레이트플러시() {
		add(CardSuit.CLUB, CardOrder.KING);
		add(CardSuit.CLUB, CardOrder.QUEEN);
		add(CardSuit.CLUB, CardOrder.JACK);
		add(CardSuit.CLUB, CardOrder.TEN);
		add(CardSuit.CLUB, CardOrder.NINE);
		
		assertEquals(new HandResult(HandRank.STRAIGHT_FLUSH, List.of(CardOrder.KING))
					, evaluator.evaluate(cards));
	}
	
	@Test
	void 포카드() {
		add(CardSuit.DIAMOND, CardOrder.FIVE);
		add(CardSuit.SPADE, CardOrder.FIVE);
		add(CardSuit.CLUB, CardOrder.FIVE);
		add(CardSuit.HEART, CardOrder.FIVE);
		add(CardSuit.DIAMOND, CardOrder.ACE);
		
		assertEquals(new HandResult(HandRank.FOUR_OF_A_KIND, List.of(CardOrder.FIVE, CardOrder.ACE))
					, evaluator.evaluate(cards));
	}
	
	@Test
	void 풀하우스() {
		add(CardSuit.DIAMOND, CardOrder.EIGHT);
		add(CardSuit.SPADE, CardOrder.EIGHT);
		add(CardSuit.CLUB, CardOrder.EIGHT);
		add(CardSuit.DIAMOND, CardOrder.NINE);
		add(CardSuit.HEART, CardOrder.NINE);
		
		assertEquals(new HandResult(HandRank.FULL_HOUSE, List.of(CardOrder.EIGHT, CardOrder.NINE))
					, evaluator.evaluate(cards));
	}
	
	@Test
	void 플러시() {
		add(CardSuit.DIAMOND, CardOrder.ACE);
		add(CardSuit.DIAMOND, CardOrder.KING);
		add(CardSuit.DIAMOND, CardOrder.JACK);
		add(CardSuit.DIAMOND, CardOrder.EIGHT);
		add(CardSuit.DIAMOND, CardOrder.SIX);
		
		assertEquals(new HandResult(HandRank.FLUSH
					, List.of(CardOrder.ACE, CardOrder.KING, CardOrder.JACK, CardOrder.EIGHT, CardOrder.SIX))
					, evaluator.evaluate(cards));
	}
	
	@Test
	void 마운틴() {
		add(CardSuit.SPADE, CardOrder.ACE);
		add(CardSuit.SPADE, CardOrder.KING);
		add(CardSuit.SPADE, CardOrder.QUEEN);
		add(CardSuit.SPADE, CardOrder.JACK);
		add(CardSuit.HEART, CardOrder.TEN);
		
		assertEquals(new HandResult(HandRank.MOUNTAIN, List.of(CardOrder.ACE))
					, evaluator.evaluate(cards));
	}
	
	@Test
	void 스트레이트() {
		add(CardSuit.SPADE, CardOrder.KING);
		add(CardSuit.HEART, CardOrder.QUEEN);
		add(CardSuit.SPADE, CardOrder.JACK);
		add(CardSuit.SPADE, CardOrder.TEN);
		add(CardSuit.SPADE, CardOrder.NINE);
		
		assertEquals(new HandResult(HandRank.STRAIGHT, List.of(CardOrder.KING))
					, evaluator.evaluate(cards));
	}
	
	@Test
	void 백스트레이트() {
		add(CardSuit.SPADE, CardOrder.ACE);
		add(CardSuit.SPADE, CardOrder.FIVE);
		add(CardSuit.SPADE, CardOrder.TWO);
		add(CardSuit.CLUB, CardOrder.THREE);
		add(CardSuit.SPADE, CardOrder.FOUR);
		
		assertEquals(new HandResult(HandRank.BACK_STRAIGHT, List.of(CardOrder.FIVE))
					, evaluator.evaluate(cards));
	}
	
	@Test 
	void 트리플() {
		add(CardSuit.SPADE, CardOrder.KING);
		add(CardSuit.DIAMOND, CardOrder.KING);
		add(CardSuit.CLUB, CardOrder.KING);
		add(CardSuit.SPADE, CardOrder.TWO);
		add(CardSuit.SPADE, CardOrder.ACE);
		
		assertEquals(new HandResult(HandRank.THREE_OF_A_KIND, List.of(CardOrder.KING, CardOrder.ACE, CardOrder.TWO))
					, evaluator.evaluate(cards));
	}
	
	@Test
	void 투페어() {
		add(CardSuit.SPADE, CardOrder.KING);
		add(CardSuit.DIAMOND, CardOrder.KING);
		add(CardSuit.CLUB, CardOrder.TWO);
		add(CardSuit.SPADE, CardOrder.TWO);
		add(CardSuit.HEART, CardOrder.ACE);
		
		assertEquals(new HandResult(HandRank.TWO_PAIR, List.of(CardOrder.KING, CardOrder.TWO, CardOrder.ACE))
					, evaluator.evaluate(cards));
	}
	
	@Test
	void 원페어() {
		add(CardSuit.SPADE, CardOrder.KING);
		add(CardSuit.DIAMOND, CardOrder.KING);
		add(CardSuit.CLUB, CardOrder.JACK);
		add(CardSuit.SPADE, CardOrder.TWO);
		add(CardSuit.HEART, CardOrder.ACE);
		
		assertEquals(new HandResult(HandRank.ONE_PAIR, List.of(CardOrder.KING, CardOrder.ACE, CardOrder.JACK, CardOrder.TWO))
					, evaluator.evaluate(cards));
	}
	
	@Test
	void 하이카드() {
		add(CardSuit.SPADE, CardOrder.KING);
		add(CardSuit.SPADE, CardOrder.QUEEN);
		add(CardSuit.SPADE, CardOrder.JACK);
		add(CardSuit.SPADE, CardOrder.TWO);
		add(CardSuit.HEART, CardOrder.ACE);
		
		assertEquals(new HandResult(HandRank.HIGH_CARD, List.of(CardOrder.ACE, CardOrder.KING, CardOrder.QUEEN, CardOrder.JACK, CardOrder.TWO))
					, evaluator.evaluate(cards));
	}
}