package console_project_2026_08_15.common.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Objects;

import console_project_2026_08_15.common.exception.UserException;

/**
 * InputReader 인터페이스를 구현한 클래스
 * 
 * 사용자 입력을 처리
 */
public class ConsoleInputReader implements InputReader {
	
	// 테스트를 위한 패키지 프라이빗
	static final String EXIT = "EXIT";
	static final String EXIT_PROMPT = "사용자 종료";
	static final String IO_PROMPT = "입출력 스트림 소진";
	static final String NUMBER_FORMAT_PROMPT = "숫자만 입력하세요.";
	static final String NUMBER_RANGE_PROMPT_FORMAT = "%d ~ %d 사이로 입력하세요.";
	static final String BOOLEAN_PROMPT_FORMAT = "%s 또는 %s 를 입력하세요.";
	
	// 출력 객체
	private final OutputWriter writer;
	
	// 입력 객체
	private final BufferedReader reader;
	
	public ConsoleInputReader(OutputWriter writer, BufferedReader reader) {
		this.writer = Objects.requireNonNull(writer);
		this.reader = Objects.requireNonNull(reader);
	}
	
	@Override
	public void pause(String prompt) {
		try {
			this.writer.print(prompt);
			
			if(this.reader.readLine().equals(EXIT)) {
				throw new UserException(EXIT_PROMPT);
			} 
		} catch (IOException e) {
			throw new RuntimeException(IO_PROMPT);
		}
	}

	@Override
	public String readString(String prompt) {
		try {
			this.writer.print(prompt);
			
			String answer = this.reader.readLine();
			if (answer == null) {
				answer = "";
			}
			answer = answer.trim();
			if (answer.equalsIgnoreCase(EXIT)) {
				throw new UserException(EXIT_PROMPT);
			}
			return answer;
			
		}catch (IOException e) {
			throw new RuntimeException(IO_PROMPT);
		}
	}

	@Override
	public int readInt(String prompt) {
		while (true) {
			String answer = this.readString(prompt);
			
			try {
				int number = Integer.parseInt(answer);
				return number;
			} catch (NumberFormatException e) {
				this.writer.println(NUMBER_FORMAT_PROMPT);
			}
		}
	}

	@Override
	public int readIntRange(String prompt, int min, int max) {
		while (true) {
			int number = this.readInt("%s (%d ~ %d) : ".formatted(prompt, min, max));
			
			if (number < min || number > max) {
				this.writer.println(NUMBER_RANGE_PROMPT_FORMAT.formatted(min, max));
			} else {
				return number;
			}
		}
	}

	@Override
	public boolean readBoolean(String prompt, String trueAnswer, String falseAnswer) {
		while (true) {
			String answer = this.readString("%s (%s/%s) : ".formatted(prompt, trueAnswer, falseAnswer));
			
			if (answer.equalsIgnoreCase(trueAnswer)) {
				return true;
			} else if (answer.equalsIgnoreCase(falseAnswer)) {
				return false;
			} else {
				this.writer.println(BOOLEAN_PROMPT_FORMAT.formatted(trueAnswer, falseAnswer));
			}
		}
	}
}
