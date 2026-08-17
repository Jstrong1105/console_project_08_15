package console_project_2026_08_15.domain.game.minesweeper;

import java.util.Map;

/**
 * CellView 를 받아 화면에 출력하는 메소드
 */
interface CellPrinter {
	
	/**
	 * 출력 메소드
	 * @param board 출력할 보드판의 정보
	 * @throws IllegalArgumentException board 가 null 이거나 비어있는 경우
	 */
	void printCell(Map<CellLocation, CellView> board, int size, CellLocation choice);
}
