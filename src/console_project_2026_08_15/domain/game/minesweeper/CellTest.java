package console_project_2026_08_15.domain.game.minesweeper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CellTest {
	
	private Cell cell;
	
	void of() {
		this.cell = new Cell();
	}
	
	@Test
	void 기본값() {
		of();
		
		assertTrue(cell.isHidden());
		assertEquals(false, cell.isMine());
		assertEquals(0, cell.getAdjacentMines());
	}
	
	@Test
	void 상태변화적용여부() {
		of();
		
		cell.toggleFlag();
		assertTrue(cell.isFlaged());
		
		cell.toggleFlag();
		
		cell.openCell();
		assertTrue(cell.isOpen());
	}
	
	@Test 
	void 인접지뢰로직() {
		of();
		IllegalStateException e = assertThrows(IllegalStateException.class, () -> cell.decrementAdjacentMines());
		assertEquals(Cell.INVALID_ADJACENT_MINES, e.getMessage());
		
		e = assertThrows(IllegalStateException.class, () -> {
			for (int i = 0; i < 9; i++) {
				cell.incrementAdjacentMines();
			}
		});
		assertEquals(Cell.INVALID_ADJACENT_MINES, e.getMessage());
	}
	
	@Test
	void 지뢰매설제거() {
		of();
		assertFalse(cell.isMine());
		cell.plantsMine();
		assertTrue(cell.isMine());
		cell.removeMine();
		assertFalse(cell.isMine());
	}
}
