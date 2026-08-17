package console_project_2026_08_15.common.thread;

import console_project_2026_08_15.common.io.OutputWriter;

public class ConsoleThreadUtil implements ThreadUtil {

	private static final String INVALID_SECOND_PROMPT = "0초 이하 시간을 정지할 수 없습니다.";
	
	private final OutputWriter writer;
	
	public ConsoleThreadUtil(OutputWriter writer) {
		this.writer = writer;
	}
	
	@Override
	public void timeStop(long milliSecond) {
		if (milliSecond <= 0) {
			throw new IllegalArgumentException(INVALID_SECOND_PROMPT);
		}
		
		try {
			Thread.sleep(milliSecond);
		} catch (InterruptedException ie) {
			Thread.currentThread().interrupt();
		}
	}

	@Override
	public void countDown(int second) {
		if (second <= 0) {
			throw new IllegalArgumentException(INVALID_SECOND_PROMPT);
		}
		
		for (int i = 0; i < second; i++) {
			this.writer.print("\r%2d초 남았습니다.".formatted(second-i));
			this.timeStop(1000L);
		}
	}
}
