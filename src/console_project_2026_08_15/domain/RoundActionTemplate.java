package console_project_2026_08_15.domain;

import console_project_2026_08_15.common.io.InputReader;

public abstract class RoundActionTemplate extends GameTemplate {

	private boolean loop;
	
	public RoundActionTemplate(InputReader reader) {
		super(reader);
	}
	
	@Override
	public void run() {
		
		do {
			
			init();
			startGame();
			
			while(isRunning()) {
				
				roundInit();
				startLoop();
				
				while(loop) {
					
					render();
					action();
					update();
				}
			}
			
		} while (restart());
	}
	
	protected void startLoop() {
		this.loop = true;
	}
	
	protected void endLoop() {
		this.loop = false;
	}
	
	protected abstract void roundInit();
	protected abstract void action();
	protected abstract void update();
}
