package console_project_2026_08_15.domain.game.minesweeper;

import java.util.Objects;

/**
 * Cell 의 정보를 전달하는 뷰 
 */
record CellView(CellStatus status, int adjacentMines) {
	
	CellView{
		Objects.requireNonNull(status);
		if (adjacentMines < 0 || adjacentMines > 8) {
			throw new IllegalStateException(Cell.INVALID_ADJACENT_MINES);
		}
	}
}
