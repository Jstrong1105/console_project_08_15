package console_project_2026_08_15.common.io;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

import console_project_2026_08_15.common.exception.UserException;

/**
 * InputReader 인터페이스를 구현한 가짜 입력 클래스
 * 
 * 입력을 반환하는 대신 Queue 에 미리 문자열을 할당하고 반환함
 * 
 * pause 가 입력 스트림을 소모하지 않음
 */
public class FakeInputReader implements InputReader {

	private static final String NOT_VALID_SENARIO = "잘못된 문자열 시나리오";
	private static final String EXIT = "EXIT";
	private static final String EXIT_MESSAGE = "사용자 종료";
	
	private final Deque<String> buffer = new ArrayDeque<>();
	
	public void addBuffer(String ... str) {
		buffer.addAll(Arrays.stream(str).toList());
	}
	
	private String getBuffer() {
		if (buffer.isEmpty()) {
			throw new IllegalStateException(NOT_VALID_SENARIO);
		}
		return buffer.pollFirst();
	}
	
	@Override
	public void pause ( String prompt ) {
	}

	@Override
	public String readString ( String prompt ) {
		
		String answer = getBuffer();
		if (EXIT.equals(answer)) {
			throw new UserException(EXIT_MESSAGE);
		}
		return answer;
	}

	@Override
	public int readInt ( String prompt ) {
		
		while (true) {
			try {
				return Integer.parseInt(readString(prompt));
			} catch (NumberFormatException e) {
				
			}
		}
	}

	@Override
	public int readIntRange ( String prompt, int min, int max ) {
		
		while (true) {
			int number = readInt(prompt);
			
			if (number >= min && number <= max) {
				return number;
			}
		}
	}

	@Override
	public boolean readBoolean ( String prompt, String trueAnswer, String falseAnswer ) {
		
		while(true) {
			String answer = readString(prompt);
			
			if (answer.equalsIgnoreCase(trueAnswer)) {
				return true;
			} else if (answer.equalsIgnoreCase(falseAnswer)) {
				return false;
			}
		}
	}
}
