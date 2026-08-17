package console_project_2026_08_15.domain.game.memory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import console_project_2026_08_15.domain.card.Card;
import console_project_2026_08_15.domain.card.CardDeck;
import console_project_2026_08_15.domain.card.CardView;
import console_project_2026_08_15.domain.card.PlayCard;

/**
 * MemoryBoard 인터페이스를 구현한 클래스
 */
class DefaultMemoryBoard implements MemoryBoard {

	private static final String INVALID_RESET_PARAM = "초기화 파라미터 오류";
	private static final String INVALID_INDEX = "유효하지 않은 인덱스";
	
	private final List<PlayCard> boardCard;
	private final CardDeck cardDeck;
	private final Random random;
	
	DefaultMemoryBoard(CardDeck cardDeck) {
		this(cardDeck, new Random());
	}
	
	DefaultMemoryBoard(CardDeck cardDeck, Random random) {
		this.boardCard = new ArrayList<>();
		this.cardDeck = cardDeck;
		this.random = random;
	}
	
	@Override
	public void init(int count, int pair) {
		if (count <= 0 || pair <= 0) {
			throw new IllegalArgumentException(INVALID_RESET_PARAM);
		}
		
		this.boardCard.clear();
		this.cardDeck.reset();
		
		for (int i = 0; i < count; i++) {
			Card card = cardDeck.drawCard().getCard();
			for (int j = 0; j < pair; j++) {
				PlayCard playCard = new PlayCard(card);
				playCard.openCard();
				this.boardCard.add(playCard);
			}
		}
		
		Collections.shuffle(boardCard, random);
	}

	@Override
	public List<CardView> getCard() {
		return this.boardCard.stream()
							  .map(PlayCard::toView)
							  .toList()
							  ;
	}

	@Override
	public void hiddenAll() {
		this.boardCard.forEach(PlayCard::hiddenCard);
	}

	@Override
	public boolean isOpen(int index) {
		checkInvalidIndex(index);
		return this.boardCard.get(index).toView().open();
	}

	private void checkInvalidIndex(int index) {
		if (index < 0 || index >= this.boardCard.size()) {
			throw new IllegalArgumentException(INVALID_INDEX);
		}
	}
	
	@Override
	public void openCard(int index) {
		checkInvalidIndex(index);
		this.boardCard.get(index).openCard();
	}

	@Override
	public boolean isSameCard(List<Integer> select) {
		return 
		select.stream()
			  .map(index -> {
				  checkInvalidIndex(index);
				  return this.boardCard.get(index).getCard();  
			  })
			  .distinct()
			  .count() == 1
			  ;
	}

	@Override
	public void hiddenCard(List<Integer> select) {
		select.stream()
			  .map(index -> {
				  checkInvalidIndex(index);
				  return this.boardCard.get(index);
			  })
			  .forEach(PlayCard::hiddenCard)
			  ;
	}
	
	@Override
	public boolean isClear() {
		return this.boardCard.stream()
						      .allMatch(playCard -> playCard.toView().open())
						      ;
	}
}
