package console_project_2026_08_15.common.io;

/**
 * 사용자 입력을 처리하는 인터페이스
 * 
 * EXIT 입력 시 UserException 발생
 */
public interface InputReader {
	
	/**
	 * 사용자가 엔터를 누를 때까지 프로그램을 일시 정지하는 메소드
	 * 입력된 값은 버린다.
	 * @param prompt 출력할 안내 메시지
	 */
	void pause(String prompt);
	
	/**
	 * 사용자가 입력한 값을 문자열로 반환하는 메소드
	 * @param prompt 출력할 안내 메시지
	 * @return 사용자 입력 값
	 */
	String readString(String prompt);
	
	/**
	 * 사용자가 입력한 값을 숫자로 반환하는 메소드
	 * 숫자가 아닌 값을 입력하면 재입력
	 * @param prompt 사용자 안내 메시지
	 * @return 사용자 입력 숫자
	 */
	int readInt(String prompt);
	
	/**
	 * 사용자가 입력한 값을 범위내에 숫자로 반환하는 메소드
	 * 숫자가 아닌 값을 입력하거나 범위를 벗어나면 재입력
	 * min, max 도 포함하여 입력 받는다.
	 * @param prompt 사용자 안내 메시지
	 * @param min 최소 숫자 
	 * @param max 최대 숫자
	 * @return 사용자 입력 숫자
	 */
	int readIntRange(String prompt, int min, int max);
	
	/**
	 * 사용자가 입력한 값을 boolean 으로 반환하는 메소드
	 * trueAnswer 혹은 falseAnswer 이 아닌 입력 시 재입력
	 * 대소문자를 구분하지 않는다.
	 * @param prompt 사용자 안내 메시지
	 * @param trueAnswer true 를 반환할 문자열
	 * @param falseAnswer false 를 반환할 문자열
	 * @return
	 */
	boolean readBoolean(String prompt, String trueAnswer, String falseAnswer);
}
