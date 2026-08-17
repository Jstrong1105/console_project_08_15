package console_project_2026_08_15.common.thread;

/**
 * 쓰레드 관리 인터페이스
 */
public interface ThreadUtil {
	
	/**
	 * 일정 시간 동안 프로그램을 정지 시키는 메소드
	 * @param milliSecond 정지시킬 밀리초
	 * @throws IllegalArgumentException millieSecond 가 0 이하인 경우 발생
	 */
	void timeStop(long milliSecond);
	
	/**
	 * 일정 시간 동안 프로그램을 정지 시키는 메소드
	 * 1초마다 남은 시간을 다시 출력해줌 
	 * @param second 정지할 초
	 * @throws IllegalArgumentException second 가 0 이하인 경우 발생
	 */
	void countDown(int second);
}
