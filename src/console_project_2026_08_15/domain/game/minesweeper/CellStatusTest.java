package console_project_2026_08_15.domain.game.minesweeper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CellStatusTest {

	private CellStatus status;
	
	@Test
	void openCell() {
		status = CellStatus.HIDE;
		assertEquals(CellStatus.OPEN, status.openCell());
		
		status = CellStatus.FLAG;
		assertEquals(CellStatus.FLAG, status.openCell());
		
		status = CellStatus.OPEN;
		assertEquals(CellStatus.OPEN, status.openCell());
		
		status = CellStatus.REVEALEDMINE;
		assertEquals(CellStatus.REVEALEDMINE, status.openCell());
	}
	
	@Test
	void toggleFlag() {
		status = CellStatus.HIDE;
		assertEquals(CellStatus.FLAG, status.toggleFlag());
		
		status = CellStatus.FLAG;
		assertEquals(CellStatus.HIDE, status.toggleFlag());
		
		status = CellStatus.OPEN;
		assertEquals(CellStatus.OPEN, status.toggleFlag());
		
		status = CellStatus.REVEALEDMINE;
		assertEquals(CellStatus.REVEALEDMINE, status.toggleFlag());
	}
}
