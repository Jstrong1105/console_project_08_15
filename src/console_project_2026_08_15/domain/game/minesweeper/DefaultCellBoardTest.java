package console_project_2026_08_15.domain.game.minesweeper;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DefaultCellBoardTest {

	private static final long SEED = 1105L;
	/*  사이즈: 5 / 시드: 1105 배치도 
		CellLocation[row=1, col=1]
		CellLocation[row=3, col=1]
		CellLocation[row=4, col=3]
		CellLocation[row=2, col=1]
		CellLocation[row=4, col=1]
		CellLocation[row=2, col=2]
		CellLocation[row=3, col=2]
		CellLocation[row=3, col=0]
		CellLocation[row=4, col=4]
		CellLocation[row=1, col=4]
		CellLocation[row=0, col=1]
		CellLocation[row=1, col=2]
		CellLocation[row=3, col=4]
		CellLocation[row=4, col=2]
		CellLocation[row=2, col=0]
		CellLocation[row=4, col=0]
		CellLocation[row=3, col=3]
		CellLocation[row=0, col=3]
		CellLocation[row=0, col=2]
		CellLocation[row=0, col=4]
		CellLocation[row=2, col=3]
		CellLocation[row=1, col=3]
		CellLocation[row=1, col=0]
		CellLocation[row=2, col=4]
		CellLocation[row=0, col=0]
	 */
	
	private DefaultCellBoard board;
	
	@BeforeEach
	void 초기화() {
		this.board = new DefaultCellBoard(new Random(SEED));
	}
	
	@Test
	void init_인자_검사() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> this.board.reset(0, 10));
		assertEquals(DefaultCellBoard.INVALID_RESET_PARAM, e.getMessage());
		
		e = assertThrows(IllegalArgumentException.class, () -> this.board.reset(1, 0));
		assertEquals(DefaultCellBoard.INVALID_RESET_PARAM, e.getMessage());
		
		e = assertThrows(IllegalArgumentException.class, () -> this.board.reset(100, 100));
		assertEquals(DefaultCellBoard.INVALID_RESET_PARAM, e.getMessage());
		
		assertDoesNotThrow(() -> this.board.reset(100, 20));
	}
	
	@Test
	void 존재하지않는좌표사용() {
		this.board.reset(5, 4);
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> this.board.openCell(new CellLocation(5, 0)));
		assertEquals(DefaultCellBoard.NOT_EXIST_CELL_LOCATION, e.getMessage());
		
		e = assertThrows(IllegalArgumentException.class, () -> this.board.toggleFlag(new CellLocation(5, 0)));
		assertEquals(DefaultCellBoard.NOT_EXIST_CELL_LOCATION, e.getMessage());
		
		e = assertThrows(IllegalArgumentException.class, () -> this.board.isOpen(new CellLocation(5, 0)));
		assertEquals(DefaultCellBoard.NOT_EXIST_CELL_LOCATION, e.getMessage());
	}
	
	@Test
	void 첫오픈지뢰_옮김확인() {
		this.board.reset(5, 20);
		assertEquals(OpenResult.SUCCESS ,this.board.openCell(new CellLocation(1, 1)));
		assertEquals(OpenResult.BOOM, this.board.openCell(new CellLocation(2, 2)));
	}
	
	@Test
	void 깃발설치후지뢰오픈() {
		this.board.reset(5, 4);
		this.board.toggleFlag(new CellLocation(1, 1));
		assertEquals(OpenResult.BLOCK, this.board.openCell(new CellLocation(1, 1)));
		
		this.board.toggleFlag(new CellLocation(1, 1));
		assertEquals(OpenResult.SUCCESS, this.board.openCell(new CellLocation(1, 1)));
	}
	
	@Test
	void 연쇄오픈확인() {
		this.board.reset(5, 4); // 지뢰 한개 (1,1)
		this.board.openCell(new CellLocation(4, 4)); // 1,1 전 까지 열림
		
		assertTrue(this.board.isOpen(new CellLocation(0,3)));
		assertTrue(this.board.isOpen(new CellLocation(1,3)));
		assertTrue(this.board.isOpen(new CellLocation(2,0)));
		assertTrue(this.board.isOpen(new CellLocation(2,1)));
		assertTrue(this.board.isOpen(new CellLocation(2,2)));
		assertTrue(this.board.isOpen(new CellLocation(2,3)));
		
		assertFalse(this.board.isOpen(new CellLocation(0,1)));
		assertFalse(this.board.isOpen(new CellLocation(1,1)));
		assertFalse(this.board.isOpen(new CellLocation(1,0)));
	}
	
	@Test
	void 인접지뢰개수증감확인() {
		this.board.reset(5, 4); // 지뢰 한개 (1,1)
		Map<CellLocation, CellView> list = this.board.getCells();
		assertEquals(1, list.get(new CellLocation(0, 0)).adjacentMines());
		assertEquals(0, list.get(new CellLocation(4, 0)).adjacentMines());
		
		assertEquals(OpenResult.SUCCESS, this.board.openCell(new CellLocation(1, 1))); // 지뢰 위치를 3,1 로 변경
		
		list = this.board.getCells();
		assertEquals(0, list.get(new CellLocation(0, 0)).adjacentMines());
		assertEquals(1, list.get(new CellLocation(4, 0)).adjacentMines());
	}
	
	@Test 
	void 지뢰개수확인() {
		this.board.reset(5, 4);
		assertEquals(1, this.board.getMineCount());
	}
	
	@Test
	void 깃발개수확인() {
		this.board.reset(5, 4);
		this.board.toggleFlag(new CellLocation(1, 1));
		assertEquals(1, this.board.getFlagCount());
		this.board.toggleFlag(new CellLocation(1,1));
		assertEquals(0, this.board.getFlagCount());
	}
	
	@Test
	void 클리어확인() {
		this.board.reset(5, 4);
		this.board.openCell(new CellLocation(4, 4));
		this.board.openCell(new CellLocation(0, 0));
		this.board.openCell(new CellLocation(0, 1));
		this.board.openCell(new CellLocation(1, 0));
		assertTrue(this.board.isClear());
	}
}
