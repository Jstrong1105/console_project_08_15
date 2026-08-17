package console_project_2026_08_15.domain.game.minesweeper;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * CellBoard 인터페이스를 구현한 클래스
 * 연쇄 오픈 , 첫 오픈 시 지뢰 아님 보장
 */
class DefaultCellBoard implements CellBoard {

	// 테스트를 위한 패키지 프라이빗
	static final String INVALID_RESET_PARAM = "유효하지 않은 초기화입니다.";
	static final String NOT_EXIST_CELL_LOCATION = "존재하지 않는 좌표입니다.";
	
	private static final int[][] DIRECTIONS = {
											  {-1,-1},{-1,0} ,{-1,1}
											 , {0,-1} /*now*/,{ 0,1}
											 , {1,-1}, {1,0} ,{ 1,1}
											  };
	
	private final Map<CellLocation, Cell> board;
	private final List<CellLocation> mineLocation;
	private final Random random;
	
	private int size;
	private int mineCount;
	private boolean first;
	
	// 실제 사용할 생성자
	DefaultCellBoard(){
		this(new Random());
	}
	
	// 테스트용 시드 고정 생성자
	DefaultCellBoard(Random random){
		this.random = random;
		this.board = new HashMap<>();
		this.mineLocation = new ArrayList<>();
		this.first = true;
	}
	
	@Override
	public Map<CellLocation, CellView> getCells() {
		Map<CellLocation, CellView> result = new HashMap<>();
		this.board.forEach((key, value) -> result.put(key, this.board.get(key).toView()));
		return result;
	}

	@Override
	public void reset(int size, int minePercent) {
		if (size <= 0 || minePercent <= 0 || minePercent >= 100) {
			throw new IllegalArgumentException(INVALID_RESET_PARAM);
		}
		
		this.board.clear();
		this.mineLocation.clear();
		this.size = size;
		this.mineCount = size * size * minePercent / 100;
		this.first = true;
		
		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				CellLocation location = new CellLocation(row, col);
				this.board.put(location, new Cell());
				this.mineLocation.add(location);
			}
		}
		
		Collections.shuffle(this.mineLocation, this.random);
		
		for (int i = 0; i < this.mineCount; i++) {
			CellLocation location = this.mineLocation.get(i);
			this.board.get(location).plantsMine();
			this.incrementAdjacentMines(location);
		}
	}
	
	// 주변 8칸 인접 지뢰 개수 증가 메소드
	private void incrementAdjacentMines(CellLocation mineLocation) {
		for (CellLocation location : this.getAdjacentCells(mineLocation)) {
			this.getCellByLocation(location).incrementAdjacentMines();
		}	
	}
	
	// 특정 칸 주변에 있는 칸들을 찾아주는 메소드 최소 3개 최대 8개
	private List<CellLocation> getAdjacentCells(CellLocation targetLocation){
		List<CellLocation> result = new ArrayList<>();
		
		for (int i = 0; i < 8; i++) {
			int row = targetLocation.row() + DIRECTIONS[i][0];
			int col = targetLocation.col() + DIRECTIONS[i][1];
			
			if (this.isValidBoundary(row, col)) {
				result.add(new CellLocation(row, col));
			}
		}
		
		return result;
	}
	
	// 유효한 범위인지 확인하는 메소드
	private boolean isValidBoundary(int row, int col) {
		return row >= 0 && col >= 0 && row < size && col < size;
	}
	
	// board 에서 해당 CellLocation 을 가진 셀을 반환하는 메소드
	// 없으면 예외 던짐
	private Cell getCellByLocation(CellLocation location) {
		Cell cell = this.board.get(location);
		
		if (cell == null) {
			throw new IllegalArgumentException(NOT_EXIST_CELL_LOCATION);
		}
		
		return cell;
	}
	
	@Override
	public boolean isOpen(CellLocation location) {
		return this.getCellByLocation(location).isOpen();
	}

	@Override
	public OpenResult openCell(CellLocation location) {
		
		Cell cell = this.getCellByLocation(location);
		
		if (cell.isFlaged() || cell.isOpen()) {
			return OpenResult.BLOCK;
		}
		
		if (first) {
			if (cell.isMine()) {
				this.replaceMine(location);
			}
			first = false;
		}
		
		if (cell.isMine()) {
			return OpenResult.BOOM;
		}
		
		cell.openCell();
		
		if (cell.getAdjacentMines() == 0) {
			openAdjacentCells(location);
		}
		
		return OpenResult.SUCCESS;
	}
	
	// 첫 입력 이 지뢰인 경우 지뢰 위치를 옮기는 메소드
	private void replaceMine(CellLocation location) {
		
		Cell originalCell = this.getCellByLocation(location);
		originalCell.removeMine();
		this.decrementAdjacentMines(location);
		
		CellLocation newMine = mineLocation.get(mineCount);
		Cell newCell = this.getCellByLocation(newMine);
		newCell.plantsMine();
		this.incrementAdjacentMines(newMine);
	}
	
	// 주변 8칸 인접 지뢰 감소 메소드
	private void decrementAdjacentMines(CellLocation removeLocation) {
		for (CellLocation location : this.getAdjacentCells(removeLocation)) {
			this.getCellByLocation(location).decrementAdjacentMines();
		}
	}
	
	// 입력한 셀이 인접 지뢰가 없는 경우 주변을 순차적으로 오픈하는 메소드
	private void openAdjacentCells(CellLocation location) {
		
		Deque<CellLocation> zeroAdjacentMineCell = new ArrayDeque<>();
		zeroAdjacentMineCell.add(location);
		
		CellLocation nowLocation = null;
		List<CellLocation> adjcentCells = null;
		
		while (!zeroAdjacentMineCell.isEmpty()) {
			
			nowLocation = zeroAdjacentMineCell.poll();
			adjcentCells = this.getAdjacentCells(nowLocation);
			
			for (CellLocation loc : adjcentCells) {
				Cell cell = this.getCellByLocation(loc);
				
				if (cell.isHidden()) {
					cell.openCell();
					
					if (cell.getAdjacentMines() == 0) {
						zeroAdjacentMineCell.add(loc);
					}
				}
			}
		}
	}

	@Override
	public void toggleFlag(CellLocation location) {
		this.getCellByLocation(location).toggleFlag();
	}

	@Override
	public boolean isClear() {
		return board.values()
					.stream()
					.allMatch(cell -> cell.isMine() || cell.isOpen());
	}
	
	@Override
	public void revealMine() {
		this.board.values()
				  .stream()
				  .filter(Cell::isMine)
				  .forEach(Cell::revealMine);
	}
	
	@Override
	public int getMineCount() {
		return this.mineCount;
	}
	
	@Override
	public int getFlagCount() {
		return (int) board.values()
						  .stream()
						  .filter(Cell::isFlaged)
						  .count();
	}
}
