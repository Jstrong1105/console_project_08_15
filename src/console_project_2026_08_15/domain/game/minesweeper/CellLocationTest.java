package console_project_2026_08_15.domain.game.minesweeper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CellLocationTest {

	private CellLocation location;
	
	private void of(int row, int col) {
		location = new CellLocation(row, col);
	}
	
	@Test
	void 음수인자() {
		IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> of(-1,0));
		assertEquals(CellLocation.CELL_LOCATION_INVALID, error.getMessage());
		
		error = assertThrows(IllegalArgumentException.class, () -> of(0,-1));
		assertEquals(CellLocation.CELL_LOCATION_INVALID, error.getMessage());
		
		error = assertThrows(IllegalArgumentException.class, () -> of(-1,-1));
		assertEquals(CellLocation.CELL_LOCATION_INVALID, error.getMessage());
	}
	
	@Test
	void 값_확인() {
		of(10,5);
		assertEquals(10, location.row());
		assertEquals(5, location.col());
	}
}
