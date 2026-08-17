package console_project_2026_08_15.domain.game.poker;

import java.util.function.Supplier;

import console_project_2026_08_15.common.io.GameIO;
import console_project_2026_08_15.common.io.InputReader;
import console_project_2026_08_15.common.io.OutputWriter;
import console_project_2026_08_15.domain.GameApp;
import console_project_2026_08_15.domain.card.CardDeck;
import console_project_2026_08_15.domain.card.CardPrinter;
import console_project_2026_08_15.domain.card.DefaultCardDeck;
import console_project_2026_08_15.domain.card.SimpleCardPrinter;

/**
 * 포커 겜블 공장
 */
public class PokerGambleFactory {
	
	private final InputReader reader;
	private final OutputWriter writer;
	private final CardDeck cardDeck;
	private final CardPrinter printer;
	private final HandEvaluator evaluator;
	private final Supplier<HandCard> handCard;
	
	public PokerGambleFactory(GameIO io) {
		this.reader = io.reader();
		this.writer = io.writer();
		this.cardDeck = new DefaultCardDeck();
		this.printer = new SimpleCardPrinter(this.writer);
		this.evaluator = new DefaultHandEvaluator();
		this.handCard = () -> new DefaultHandCard();
	}
	
	public GameApp getGame() {
		return new PokerGamble(reader, writer, cardDeck, printer, evaluator, handCard); 
	}
}