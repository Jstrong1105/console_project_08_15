package console_project_2026_08_15.domain;

import console_project_2026_08_15.common.io.InputReader;

public abstract class SimpleActionTemplate extends GameTemplate {
	
	public SimpleActionTemplate(InputReader reader) {
		super(reader);
	}

	@Override
	public void run() {
		
		do {
			
			init();
			startGame();
			
			while (isRunning()) {
				render();
				action();
				update();
			}
			
		} while (restart());
	}
	
	protected abstract void action();
	protected abstract void update();
}
