package console_project_2026_08_15.domain.game.minesweeper;

import console_project_2026_08_15.common.io.GameIO;
import console_project_2026_08_15.domain.GameApp;

/**
 * minesweeper 패키지에서 유일한 public 접근제어자를 가진 클래스
 * 외부와의 연락망
 * 내부에서 필요한 인스턴스를 생성하고 조립해 완성된 GameApp 을 반환한다.
 */
public class MinesweeperFactory {
	
	private final GameIO io;
	
	public MinesweeperFactory(GameIO io) {
		this.io = io;
	}
	
	public GameApp getGame() {		
		CellBoard board = new DefaultCellBoard();
		CellPrinter printer = new ConsoleCellPrinter(io.writer());
		return new MinesweeperApp(io, board, printer);
	}
}
