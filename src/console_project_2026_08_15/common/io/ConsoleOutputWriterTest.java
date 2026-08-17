package console_project_2026_08_15.common.io;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import console_project_2026_08_15.common.exception.OutputNullException;

class ConsoleOutputWriterTest {

	private ConsoleOutputWriter writer = new ConsoleOutputWriter();
	
	@Test
	void print_null_입력() {
		assertThrows(OutputNullException.class, () -> writer.print(null));
	}
	
	@Test
	void println_null_입력() {
		assertThrows(OutputNullException.class, () -> writer.println(null));
	}
}
