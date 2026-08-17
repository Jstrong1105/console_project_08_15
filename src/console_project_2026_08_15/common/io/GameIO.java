package console_project_2026_08_15.common.io;

import java.util.Objects;

public record GameIO(InputReader reader, OutputWriter writer) {
	public GameIO{
		Objects.requireNonNull(reader);
		Objects.requireNonNull(writer);
	}
}
