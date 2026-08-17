package console_project_2026_08_15.common.io;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StringReader;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import console_project_2026_08_15.common.exception.UserException;

public class ConsoleInputReaderTest {
	
	private FakeOutputWriter writer = new FakeOutputWriter();
	
	private ConsoleInputReader reader;
	
	private void readerOf(String s) {
		reader = new ConsoleInputReader(writer, new BufferedReader(new StringReader(s)));
	}
	
	@Test
	void 생성자_null() {
		assertThrows(NullPointerException.class, () -> new ConsoleInputReader(null, new BufferedReader(new InputStreamReader(System.in))));
		assertThrows(NullPointerException.class, () -> new ConsoleInputReader(writer, null));
		assertThrows(NullPointerException.class, () -> new ConsoleInputReader(null, null));
	}
	
	@Test
	void 탈출코드() {
		readerOf("EXIT\nEXIT");
		UserException e = assertThrows(UserException.class, () -> reader.readString(""));
		assertEquals(ConsoleInputReader.EXIT_PROMPT, e.getMessage());
		e = assertThrows(UserException.class, () -> reader.pause(""));
		assertEquals(ConsoleInputReader.EXIT_PROMPT, e.getMessage());
	}
	
	@Test
	void readString_테스트() {
		readerOf("hello");
		assertEquals("hello", reader.readString("질문"));
		assertEquals("질문", writer.output());
	}
	
	@ParameterizedTest
	@ValueSource(strings = {"adsadsd","3.0","-4jk4\n\nsfdfs\n","?KJ(*&J"})
	void readInt_테스트(String s) {
		readerOf(s + "\n5");
		assertEquals(5, reader.readInt(""));
		assertTrue(writer.output().contains(ConsoleInputReader.NUMBER_FORMAT_PROMPT));
	}
	
	@Test
	void readIntRange_경계테스트() {
		readerOf("0\n1\n2\n11\n10\n9");
		int min = 1;
		int max = 10;
		
		assertEquals(1, reader.readIntRange("", min, max));
		assertEquals(2, reader.readIntRange("", min, max));
		assertEquals(10, reader.readIntRange("", min, max));
		assertEquals(9, reader.readIntRange("", min, max));
		assertTrue(writer.output().contains(ConsoleInputReader.NUMBER_RANGE_PROMPT_FORMAT.formatted(min,max)));
	}
	
	@Test
	void readBoolean_테스트() {
		readerOf("a\nb\nc\ny\nY\nn\nN");
		String y = "Y";
		String n = "N";
		
		assertTrue(reader.readBoolean("", y, n));
		assertTrue(reader.readBoolean("", y, n));
		assertFalse(reader.readBoolean("", y, n));
		assertFalse(reader.readBoolean("", y, n));
		assertTrue(writer.output().contains(ConsoleInputReader.BOOLEAN_PROMPT_FORMAT.formatted(y,n)));
	}
}
