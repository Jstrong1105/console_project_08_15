package console_project_2026_08_15.common.io;

/**
 * 출력을 담당하는 인터페이스
 * 출력할 message 가 null 인 경우
 * OutputNullException 발생
 */
public interface OutputWriter {
	
	/**
	 * 메세지 출력 개행 X
	 * @param message 출력할 메세지
	 */
	void print(String message);
	
	/**
	 * 메세지 출력 개행 O
	 * @param message 출력할 메시지
	 */
	void println(String message);
}
