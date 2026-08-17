package console_project_2026_08_15.domain.game.memory;

import java.util.List;

import console_project_2026_08_15.domain.card.CardView;

/**
 * 카드를 관리하는 인터페이스 
 */
interface MemoryBoard {
	
	/**
	 * 카드 초기화
	 * @param count 카드의 종류 
	 * @param pair  각 카드별 개수
	 * @throw IllegalArgumentException 파라미터 중 0 이하가 한개라도 존재한다면 발생
	 */
	void init(int count, int pair);
	
	/**
	 * 카드 뭉치 반환 메소드
	 * 출력 시 사용
	 * @return 카드 뭉치
	 */
	List<CardView> getCard();
	
	/**
	 * 모든 카드를 숨김 상태로 바꾸는 메소드
	 * 게임 시작 시 전체를 오픈 상태로 만들어 출력하고 
	 * 다시 숨길 때 사용 
	 */
	void hiddenAll();
	
	/**
	 * 한장의 카드가 열린 상태인지 확인하는 메소드
	 * @param index 확인할 카드의 인덱스
	 * @return 열림 여부
	 * @throws IllegalArgumentException index 가 0 미만 혹은 전체 크기를 벗어난 경우 발생
	 */
	boolean isOpen(int index);
	
	/**
	 * 한장을 오픈하는 메소드
	 * @param index 오픈할 카드
	 * @throw IllegalArgumentException index 가 0 미만 혹은 전체 크기를 벗어난 경우 발생
	 */
	void openCard(int index);
	
	/**
	 * 사용자가 선택한 카드 들이 전부 같은 카드 인지 확인하는 메소드
	 * 같지 않다면 다시 숨김 처리를 한다.
	 * @param select 선택한 인덱스 번호들
	 * @return 같은 카드 여부
	 * @throw IllegalArgumentException List 의 값 중 하나라도 0 미만 혹은 전체 크기를 벗어난 경우 발생
	 */
	boolean isSameCard(List<Integer> select);
	
	/**
	 * 선택한 카드가 같지 않아서 다시 숨기는 메소드
	 * @param select 선택한 카드
	 * @throw IllegalArgumentException List 의 값 중 하나라도 0 미만 혹은 전체 크기를 벗어난 경우 발생 
	 */
	void hiddenCard(List<Integer> select);
	
	/** 클리어 여부 */
	boolean isClear();
}
