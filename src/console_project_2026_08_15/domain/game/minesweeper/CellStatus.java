package console_project_2026_08_15.domain.game.minesweeper;

/**
 * 한칸의 셀이 가지는 상태
 * 
 * 전이 규칙 보유
 */
enum CellStatus {
	OPEN, HIDE, FLAG, REVEALEDMINE;
	
	CellStatus openCell() {
		return switch (this) {
			case OPEN -> OPEN;
			case FLAG -> FLAG;
			case HIDE -> OPEN;
			case REVEALEDMINE -> REVEALEDMINE;
		};
	}
	
	CellStatus toggleFlag() {
		return switch (this) {
			case OPEN -> OPEN;
			case FLAG -> HIDE;
			case HIDE -> FLAG;
			case REVEALEDMINE -> REVEALEDMINE;
		};
	}
	
	CellStatus revealMine() {
		return REVEALEDMINE;
	}
}
