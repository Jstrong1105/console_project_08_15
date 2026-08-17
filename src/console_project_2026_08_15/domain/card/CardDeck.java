package console_project_2026_08_15.domain.card;

/**
 * 카드를 나누어주는 인터페이스
 */
public interface CardDeck {
	
	/**
	 * 내부에서 생성한 카드덱에서 한장을 나누어주는 메소드
	 * @return 카드 한장
	 * @throws IllegalStateException 내부 카드덱에 카드가 한장도 없다면 발생
	 */
	PlayCard drawCard();
	
	/**
	 * 카드덱을 초기화하는 메소드
	 * 초기화전에 나누어준 카드와 혼동되지 않도록 할 것
	 * 인스턴스 생성 시 reset 1회 자동 실행
	 */
	void reset();
}