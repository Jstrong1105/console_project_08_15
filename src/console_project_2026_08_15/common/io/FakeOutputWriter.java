package console_project_2026_08_15.common.io;

import console_project_2026_08_15.common.exception.OutputNullException;

/**
 * OutputWriter 인터페이스를 구현한 가짜 클래스
 * 
 * 테스트에 사용함
 * 
 * 문자열을 출력하는 대신 멤버 변수에 저장하고 그걸 반환하는 기능 보유
 */
public class FakeOutputWriter implements OutputWriter {

	private static final String NULL_MESSAGE = "비어있는 출력 문자";
	
	private StringBuilder sb = new StringBuilder();
	
	@Override
	public void print ( String message ) {
		if (message == null) {
			throw new OutputNullException(NULL_MESSAGE);
		}
		this.sb.append(message);
	}

	@Override
	public void println ( String message ) {
		if (message == null) {
			throw new OutputNullException(NULL_MESSAGE);
		}
		this.sb.append(message).append("\n");
	}
	
	public String output() {
		return this.sb.toString();
	}
}
