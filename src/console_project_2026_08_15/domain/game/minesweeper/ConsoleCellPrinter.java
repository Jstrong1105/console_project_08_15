package console_project_2026_08_15.domain.game.minesweeper;

import java.util.Map;

import console_project_2026_08_15.common.ConsoleAnsi;
import console_project_2026_08_15.common.io.OutputWriter;

/**
 * CellPrinter 인터페이스를 구현한 클래스
 * CellView 목록을 받아 화면을 구성하는 문자열을 만들고
 * OutputWriter 를 통해 출력한다.
 */
class ConsoleCellPrinter implements CellPrinter {
	
	private static final String INVALID_BOARD = "유효하지 않은 보드 입니다.";
	
	private static final String HIDDEN_SYMBOL = " ■ ";
	private static final String FLAGED_SYMBOL = " P ";
	private static final String MINE_SYMBOL = ConsoleAnsi.TXT_RED + " ※ " + ConsoleAnsi.RESET;
	private static final String[] OPEN_SYMBOL = 
										{" □ "
										,ConsoleAnsi.TXT_GREEN + " ① " + ConsoleAnsi.RESET
										,ConsoleAnsi.TXT_BLUE + " ② " + ConsoleAnsi.RESET
										,ConsoleAnsi.TXT_RED + " ③ " + ConsoleAnsi.RESET
										,ConsoleAnsi.TXT_RED + " ④ " + ConsoleAnsi.RESET
										,ConsoleAnsi.TXT_RED + " ⑤ " + ConsoleAnsi.RESET
										,ConsoleAnsi.TXT_RED + " ⑥ " + ConsoleAnsi.RESET
										,ConsoleAnsi.TXT_RED + " ⑦ " + ConsoleAnsi.RESET
										,ConsoleAnsi.TXT_RED + " ⑧ " + ConsoleAnsi.RESET
										};
	
	private final OutputWriter writer;
	
	public ConsoleCellPrinter (OutputWriter writer) {
		this.writer = writer;
	}
	
	@Override
	public void printCell (Map<CellLocation, CellView> board, int size, CellLocation choice) {
		
		if (board == null || board.isEmpty()) {
			throw new IllegalArgumentException(INVALID_BOARD);
		}
		
		StringBuffer buffer = new StringBuffer();
		
		buffer.append("==".repeat(size));
		buffer.append("지뢰찾기");
		buffer.append("==".repeat(size));
		buffer.append("\n");
		buffer.append("====".repeat(size)).append("========");
		
		buffer.append("\n");
		
		buffer.append("       ");
		for (int i = 1; i <= size; i++) {
			buffer.append(" ").append("%2d".formatted(i));
		}
		buffer.append("\n");
		buffer.append("       ");
		buffer.append("┌");
		for (int i = 0; i < size; i++) {
			buffer.append("───");
		}
		buffer.append("┐");
		buffer.append("\n");
		
		for (int row = 0; row < size; row++) {
			
			buffer.append("    %2d".formatted(row + 1)).append(" │");
			
			for (int col = 0; col < size; col++) {
				CellLocation location = new CellLocation(row, col);
				
				String symbol = getSymbol(board.get(location));
				
				if (location.equals(choice)) {
					symbol = ConsoleAnsi.BG_YELLOW_TXT_GREEN + symbol + ConsoleAnsi.RESET;
				}
				
				buffer.append(symbol);
			}
			
			buffer.append("│");
			
			buffer.append("\n");
		}
		
		buffer.append("       ");
		buffer.append("└");
		for (int i = 0; i < size; i++) {
			buffer.append("───");
		}
		buffer.append("┘");
		buffer.append("\n");
		
		this.writer.print(buffer.toString());
	}
	
	private String getSymbol(CellView cell) {
		return switch(cell.status()) {
			case HIDE -> HIDDEN_SYMBOL;
			case FLAG -> FLAGED_SYMBOL;
			case REVEALEDMINE -> MINE_SYMBOL;
			case OPEN -> OPEN_SYMBOL[cell.adjacentMines()];
		};
	}
}
