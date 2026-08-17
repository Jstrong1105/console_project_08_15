package console_project_2026_08_15.domain;

import console_project_2026_08_15.common.io.InputReader;

public abstract class DoubleActionTemplate extends GameTemplate
{
	public DoubleActionTemplate(InputReader reader)
	{
		super(reader);
	}

	@Override
	public void run()
	{
		do
		{
			init();
			startGame();
			
			while(isRunning()) {
				render();
				firstAction();
				render();
				secondAction();
			}
			
		} while (restart());
	}
	
	protected abstract void firstAction();
	protected abstract void secondAction();
}
