package console_project_2026_08_15.domain.game.memory;

import console_project_2026_08_15.common.io.GameIO;
import console_project_2026_08_15.common.thread.ConsoleThreadUtil;
import console_project_2026_08_15.common.thread.ThreadUtil;
import console_project_2026_08_15.domain.GameApp;
import console_project_2026_08_15.domain.card.CardDeck;
import console_project_2026_08_15.domain.card.CardPrinter;
import console_project_2026_08_15.domain.card.DefaultCardDeck;
import console_project_2026_08_15.domain.card.SimpleCardPrinter;

public class MemoryGameFactory {
	
	private final GameIO io;
	
	public MemoryGameFactory(GameIO io) {
		this.io = io;
	}
	
	public GameApp getGame() {
		
		CardDeck cardDeck = new DefaultCardDeck();
		MemoryBoard board = new DefaultMemoryBoard(cardDeck);
		CardPrinter printer = new SimpleCardPrinter(this.io.writer());
		ThreadUtil thread = new ConsoleThreadUtil(this.io.writer());
		
		return new MemoryGame(this.io, board, printer, thread);
	}
}
