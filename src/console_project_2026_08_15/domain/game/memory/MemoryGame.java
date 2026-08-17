package console_project_2026_08_15.domain.game.memory;

import java.util.ArrayList;
import java.util.List;

import console_project_2026_08_15.common.ConsoleAnsi;
import console_project_2026_08_15.common.io.GameIO;
import console_project_2026_08_15.common.io.InputReader;
import console_project_2026_08_15.common.io.OutputWriter;
import console_project_2026_08_15.common.thread.ThreadUtil;
import console_project_2026_08_15.domain.SimpleActionTemplate;
import console_project_2026_08_15.domain.card.CardPrinter;
import console_project_2026_08_15.domain.card.CardView;

class MemoryGame extends SimpleActionTemplate {

	private static final int MIN_SIZE = 4;
	private static final int MAX_SIZE = 8;
	private static final String SIZE_INPUT_PROMPT = "카드의 종류 수 : ";
	private static final int MIN_PAIR = 2;
	private static final int MAX_PAIR = 4;
	private static final String PAIR_INPUT_PROMPT = "카드별 장 수 : ";
	private static final int SHOW_TIME = 15;
	private static final int FAIL_TIME = 3;
	private static final int SUCCESS_TIME = 1;
	
	private static final String OPEN_CARD_SELECT_PROMPT = "오픈할 카드 : ";
	private static final String INVALID_OPEN_CARD_INDEX = "이미 오픈된 카드입니다.";
	
	private static final String IS_SAME_CARD = "같은 카드입니다.";
	private static final String IS_NOT_SAME_CARD = "다른 카드입니다.";
	private static final String CLEAR_PROMPT = "\n게임 클리어";
	
	private final InputReader reader;
	private final OutputWriter writer;
	
	private final MemoryBoard board;
	private final CardPrinter printer;
	
	private final ThreadUtil thread;
	
	private int size;
	private int pair;
	
	private final List<Integer> select;
	 
	MemoryGame(GameIO io, MemoryBoard board, CardPrinter printer, ThreadUtil thread) {
		super(io.reader());
		this.reader = io.reader();
		this.writer = io.writer();
		this.board = board;
		this.printer = printer;
		this.thread = thread;
		this.select = new ArrayList<>();
	}
	
	@Override
	protected void init() {
		this.writer.println(ConsoleAnsi.SCREEN_CLEAR);
		this.size = this.reader.readIntRange(SIZE_INPUT_PROMPT, MIN_SIZE, MAX_SIZE);
		this.pair = this.reader.readIntRange(PAIR_INPUT_PROMPT, MIN_PAIR, MAX_PAIR);
		
		this.board.init(size, pair);
		
		this.render();
		this.thread.countDown(SHOW_TIME);
		this.board.hiddenAll();
	}
	
	@Override
	protected void render() {
		this.writer.print(ConsoleAnsi.SCREEN_CLEAR);
		List<CardView> cards = this.board.getCard();
		
		for (int i = 0; i < pair; i++) {
			this.printer.printCard(cards.stream().skip(i * size).limit(size).toList());
			this.writer.println("");
		}
	}

	@Override
	protected void action() {
		this.select.clear();
		
		while (this.select.size() < this.pair) {
			int answer = this.reader.readIntRange(OPEN_CARD_SELECT_PROMPT, 1, this.size * this.pair)-1;
			
			if (this.board.isOpen(answer)) {
				this.writer.println(INVALID_OPEN_CARD_INDEX);
			} else {
				this.board.openCard(answer);
				this.select.add(answer);
				this.render();
			}
		}
	}

	@Override
	protected void update() {
		if (this.board.isSameCard(this.select)) {
			this.writer.println(IS_SAME_CARD);
			this.thread.countDown(SUCCESS_TIME);
			
			if (this.board.isClear()) {
				this.writer.println(CLEAR_PROMPT);
				endGame();
			}
		} else {
			this.writer.println(IS_NOT_SAME_CARD);
			this.thread.countDown(FAIL_TIME);
			this.board.hiddenCard(this.select);
		}
	}
}
