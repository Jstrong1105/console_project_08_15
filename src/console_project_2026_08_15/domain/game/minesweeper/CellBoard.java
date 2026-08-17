package console_project_2026_08_15.domain.game.minesweeper;

import java.util.Map;

/**
 * 지뢰찾기 보드판
 * 
 * Cell 들을 가지고 각각의 Cell 과 상호작용이 가능하도록 구성된 인터페이스
 */
interface CellBoard {
	
	/**
	 * 출력에 사용할 정보를 반환하는 메소드
	 * @return 출력 정보
	 */
	Map<CellLocation, CellView> getCells();
	
	/**
	 * 보드판을 초기화하는 메소드
	 * board 기능을 사용하기전에 반드시 reset 을 실행해야 다른 기능이 정상적으로 동작한다.
	 * @param size 보드판의 가로,세로 크기
	 * @param minePercent 지뢰의 비율
	 * @throws IllegalArgumentException 사이즈가 0이하 거나, 지뢰 비율이 0이하 거나, 지뢰 비율이 100 이상이면 발생
	 */
	void reset(int size, int minePercent);
	
	/**
	 * 특정 위치의 셀이 열려있는 지 확인하는 메소드
	 * @param location 확인할 셀의 위치
	 * @return 열림 여부
	 * @throws IllegalArgumentException 조회하려는 위치의 셀이 존재하지 않는다면
	 */
	boolean isOpen(CellLocation location);
	
	/**
	 * 특정 칸을 오픈하고 그 결과를 확인하는 메소드
	 * @param location 오픈할 위치
	 * @return 오픈한 결과
	 * @throws IllegalArgumentException 조회하려는 위치의 셀이 존재하지 않는다면
	 */
	OpenResult openCell(CellLocation location);
	
	/**
	 * 특정 칸의 깃발을 설치하거나 회수하는 메소드
	 * @param location 처리할 위치
	 * @throws IllegalArgumentException 처리하려는 위치의 셀이 존재하지 않다면
	 */
	void toggleFlag(CellLocation location);
	
	/**
	 * 클리어 여부를 반환하는 메소드
	 * 클리어는 지뢰가 아닌 모든 셀이 열려있어야 한다.
	 * @return 클리어 여부
	 */
	boolean isClear();
	
	/**
	 * 게임이 종료되어 모든 지뢰를 공개하는 메소드
	 */
	void revealMine();
	
	/**
	 * 지뢰의 개수를 반환하는 메소드
	 * @return 지뢰의 개수
	 */
	int getMineCount();
	
	/**
	 * 깃발의 개수를 반환하는 메소드
	 * @return 깃발의 개수
	 */
	int getFlagCount();
}
