package console_project_2026_08_15.domain.game.minesweeper;

/**
 * 지뢰찾기 좌표
 */
record CellLocation(int row, int col) {
	
	// 테스트를 위한 패키지 프라이빗
	static final String CELL_LOCATION_INVALID = "좌표값은 음수가 될 수 없습니다.";
	
	CellLocation{
		if (row < 0 || col < 0) {
			throw new IllegalArgumentException(CELL_LOCATION_INVALID);
		}
	}
}
