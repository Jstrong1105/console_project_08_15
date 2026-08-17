package console_project_2026_08_15.common.exception;

/**
 * 출력 스트림에 NULL 입력 시 발생하는 예외
 */
public class OutputNullException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	public OutputNullException(String message) {
		super(message);
	}
}
