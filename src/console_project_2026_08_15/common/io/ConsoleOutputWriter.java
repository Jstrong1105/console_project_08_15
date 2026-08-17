package console_project_2026_08_15.common.io;

import console_project_2026_08_15.common.exception.OutputNullException;

/**
 * OutputWriter 를 구현한 클래스
 */
public class ConsoleOutputWriter implements OutputWriter {

	// 테스트를 위한 패키지 프라이빗
	static final String NULL_MESSAGE = "유효하지 않은 메시지입니다.";
	
	@Override
	public void print(String message) {
		if (message == null) {
			throw new OutputNullException(NULL_MESSAGE);
		}
		System.out.print(message);
	}

	@Override
	public void println(String message) {
		if (message == null) {
			throw new OutputNullException(NULL_MESSAGE);
		}
		System.out.println(message);
	}
}
