package console_project_2026_08_15.domain.game.minesweeper;

import console_project_2026_08_15.common.ConsoleAnsi;
import console_project_2026_08_15.common.io.GameIO;
import console_project_2026_08_15.common.io.InputReader;
import console_project_2026_08_15.common.io.OutputWriter;
import console_project_2026_08_15.domain.DoubleActionTemplate;

/**
 * GameTemplate 을 상속받아 구현한 지뢰찾기 클래스
 */
class MinesweeperApp extends DoubleActionTemplate {

	private static final String WELCOME_PROMPT = "======== 지뢰찾기 ========\n==========================";
	
	private static final String INPUT_SIZE_PROMPT = "보드판의 크기를 설정합니다.";
	private static final int MIN_SIZE = 10;
	private static final int MAX_SIZE = 20;
	
	private static final String MINE_COUNT_FORMAT = "지뢰의 수: %d";
	private static final String FLAG_COUNT_FORMAT = "깃발의 수: %d";
	
	private static final String INPUT_MINE_PERCENT_PROMPT = "지뢰의 비율을 설정합니다.";
	private static final int MIN_MINE_PERCENT = 10;
	private static final int MAX_MINE_PERCENT = 20;
	
	private static final String INPUT_ROW_PROMPT = "행을 선택하세요.";
	private static final String INPUT_COL_PROMPT = "열을 선택하세요.";
	private static final String ALREADY_OPEN_CELL = "이미 열린 셀입니다.";
	
	private static final String OPEN_ACTION_PROMPT = "1. 열기";
	private static final String TOGGLE_FLAG_ACTION_PROMPT = "2. 깃발 설치/회수";
	private static final String CANCEL_ACTION_PROMPT = "3. 선택 취소";
	private static final String ACTION_CHOICE_PROMPT = "번호를 선택하세요.";
	
	private static final String CAN_NOT_OPEN_CELL = "열 수 없는 셀 입니다.";
	
	private static final String FAIL_PROMPT = "지뢰를 밟았습니다.";
	private static final String SUCCESS_PROMPT = "모든 지뢰를 피했습니다.";
	
	private final InputReader reader;
	private final OutputWriter writer;
	
	private final CellBoard board;
	private final CellPrinter printer;
	
	private int size; 
	private int minePercent;
	
	private CellLocation choice; // 플레이어가 현재 선택한 좌표
	
	protected MinesweeperApp(GameIO io, CellBoard board, CellPrinter printer) {
		super(io.reader());
		this.reader = io.reader();
		this.writer = io.writer();
		this.board = board;
		this.printer = printer;
	}

	@Override
	protected void init() {
		this.writer.println(ConsoleAnsi.SCREEN_CLEAR);
		this.writer.println(WELCOME_PROMPT);
		
		this.size = this.reader.readIntRange(INPUT_SIZE_PROMPT, MIN_SIZE, MAX_SIZE);
		this.minePercent = this.reader.readIntRange(INPUT_MINE_PERCENT_PROMPT, MIN_MINE_PERCENT, MAX_MINE_PERCENT);
		this.board.reset(size, minePercent);
		choice = null;
	}

	@Override
	protected void render()
	{
		this.writer.println(ConsoleAnsi.SCREEN_CLEAR);
		this.printer.printCell(this.board.getCells(), this.size, this.choice);
		this.writer.println(MINE_COUNT_FORMAT.formatted(this.board.getMineCount()));
		this.writer.println(FLAG_COUNT_FORMAT.formatted(this.board.getFlagCount()));
	}
	

	@Override
	protected void firstAction()
	{
		int row = 0;
		int col = 0;
		while (this.choice == null) {
			row = this.reader.readIntRange(INPUT_ROW_PROMPT, 1, this.size) - 1;
			col = this.reader.readIntRange(INPUT_COL_PROMPT, 1, this.size) - 1;
			
			if (this.board.isOpen(new CellLocation(row, col))) {
				this.reader.pause(ALREADY_OPEN_CELL);
			} else {
				this.choice = new CellLocation(row, col);
			}
		}
	}

	@Override
	protected void secondAction()
	{
		this.writer.println(OPEN_ACTION_PROMPT);
		this.writer.println(TOGGLE_FLAG_ACTION_PROMPT);
		this.writer.println(CANCEL_ACTION_PROMPT);
		
		int answer = this.reader.readIntRange(ACTION_CHOICE_PROMPT, 1, 3);
		
		if (answer == 1) {
			this.openCell();
		} else if (answer == 2) {
			this.toggleFlag();
		} else {
			this.cancel();
		}
	}
	
	private void openCell() {
		OpenResult result = this.board.openCell(choice);
		this.cancel();
		if (result == OpenResult.BLOCK) {
			this.reader.pause(CAN_NOT_OPEN_CELL);
		} else if (result == OpenResult.BOOM) {
			this.finish(result);
		} else if (this.board.isClear()){
			this.finish(result);
		}
	}
	
	private void finish(OpenResult result) {
		
		this.writer.println(ConsoleAnsi.SCREEN_CLEAR);
		this.board.revealMine();
		this.printer.printCell(this.board.getCells(), this.size, null);
		
		String message = SUCCESS_PROMPT;
		
		if (result == OpenResult.BOOM) {
			message = FAIL_PROMPT;
		}		
		
		this.reader.pause(message);
		super.endGame();
	}
	
	private void toggleFlag() {
		this.board.toggleFlag(this.choice);
		this.cancel();
	}
	
	private void cancel() {
		this.choice = null;
	}
}
