package console_project_2026_08_15.domain.game.poker;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import console_project_2026_08_15.domain.card.CardOrder;


class HandResultTest {

	private HandResult result;
	private List<CardOrder> kickers;
	
	@BeforeEach
	void 초기화() {
		kickers = new ArrayList<>();
	}
	
	@Test
	void 결과_null() {
		assertThrows(NullPointerException.class, () -> result = new HandResult(null, null));
	}

	@Test
	void 키커_null() {
		assertThrows(NullPointerException.class, () -> result = new HandResult(HandRank.BACK_STRAIGHT, null));
	}
	
	@Test
	void 키커수_오류() {
		
		// 키커 수 0
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {	
			result = new HandResult(HandRank.FLUSH, kickers);
		});
		assertEquals(HandResult.NOT_VALID_KICKERS, e.getMessage());
		
		kickers.add(CardOrder.ACE);
		kickers.add(CardOrder.EIGHT);
		kickers.add(CardOrder.FOUR);
		kickers.add(CardOrder.JACK);
		
		// 키커 5개여야 하는 FLUSH 에 키커 4개 짜리 넘김
		e = assertThrows(IllegalArgumentException.class, () -> {	
			result = new HandResult(HandRank.FLUSH, kickers);
		});
		assertEquals(HandResult.NOT_VALID_KICKERS, e.getMessage());
	}
	
	@Test
	void 승패판독_족보다름() {
		kickers.add(CardOrder.ACE);
		result = new HandResult(HandRank.ROYAL_FLUSH, kickers);
		HandResult o = new HandResult(HandRank.STRAIGHT, kickers);
		assertEquals(1, result.compareTo(o));
	}
	
	@Test
	void 승패판독_키커다름() {
		kickers.add(CardOrder.ACE);
		kickers.add(CardOrder.KING);
		kickers.add(CardOrder.JACK);
		kickers.add(CardOrder.FIVE);
		kickers.add(CardOrder.THREE);
		result = new HandResult(HandRank.FLUSH, kickers);
		
		List<CardOrder> oKickers = new ArrayList<>();
		oKickers.add(CardOrder.ACE);
		oKickers.add(CardOrder.KING);
		oKickers.add(CardOrder.JACK);
		oKickers.add(CardOrder.FIVE);
		oKickers.add(CardOrder.TWO);
		HandResult o = new HandResult(HandRank.FLUSH, oKickers);
		assertEquals(1, result.compareTo(o));
	}
	
	@Test
	void getShowName_확인() {
		kickers.add(CardOrder.ACE);
		result = new HandResult(HandRank.ROYAL_FLUSH, kickers);
		assertEquals("로얄플러시", result.getShowName());
		result = new HandResult(HandRank.STRAIGHT, kickers);
		assertEquals("A 스트레이트", result.getShowName());
		kickers.add(CardOrder.FIVE);
		result = new HandResult(HandRank.FULL_HOUSE, kickers);
		assertEquals("A,5 풀하우스", result.getShowName());
	}
}