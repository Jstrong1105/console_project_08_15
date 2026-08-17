package console_project_2026_08_15.domain.game.minesweeper;

/**
 * 지뢰찾기에서 한칸을 담당하는 클래스
 */
class Cell {
	
	// 테스트를 위한 패키지 프라이빗
	static final int MAX_ADJACENT_MINES = 8;
	static final String INVALID_ADJACENT_MINES = "유효하지 않은 인접 지뢰 수입니다.";
	
	private CellStatus status;
	private int adjacentMines;
	private boolean mine;
	
	Cell(){
		this.status = CellStatus.HIDE;
		this.adjacentMines = 0;
		this.mine = false;
	}

	CellView toView() {
		return new CellView(this.status, this.adjacentMines);
	}
	
	void openCell() {
		this.status = this.status.openCell();
	}
	
	void toggleFlag() {
		this.status = this.status.toggleFlag();
	}
	
	void incrementAdjacentMines() {
		this.adjacentMines++;
		
		if (this.adjacentMines > MAX_ADJACENT_MINES) {
			this.adjacentMines = MAX_ADJACENT_MINES;
			throw new IllegalStateException(INVALID_ADJACENT_MINES);
		}
	}
	
	void decrementAdjacentMines() {
		this.adjacentMines--;
		
		if(this.adjacentMines < 0) {
			this.adjacentMines = 0;
			throw new IllegalStateException(INVALID_ADJACENT_MINES);
		}
	}
	
	void plantsMine() {
		this.mine = true;
	}
	
	void removeMine() {
		this.mine = false;
	}
	
	void revealMine() {
		this.status = this.status.revealMine();
	}
	
	// getter
	boolean isOpen() {
		return this.status == CellStatus.OPEN;
	}
	
	boolean isHidden() {
		return this.status == CellStatus.HIDE;
	}
	
	boolean isFlaged() {
		return this.status == CellStatus.FLAG;
	}
	
	int getAdjacentMines() {
		return this.adjacentMines;
	}
	
	boolean isMine() {
		return this.mine;
	}
}
