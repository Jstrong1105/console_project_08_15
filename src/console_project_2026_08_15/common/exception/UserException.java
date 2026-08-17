package console_project_2026_08_15.common.exception;

/**
 * 사용자가 의도적으로 발생시킨 예외
 */
public class UserException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public UserException(String message) {
		super(message);
	}
}
