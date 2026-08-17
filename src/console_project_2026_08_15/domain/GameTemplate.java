package console_project_2026_08_15.domain;

import console_project_2026_08_15.common.io.InputReader;

/**
 * 모든 템플릿이 공유하는 요소를 정의한 템플릿
 */
public abstract class GameTemplate implements GameApp
{
	private static final String RESTART_PROMPT = "다시 시작하시겠습니까?";
	private static final String RESTART_Y = "Y";
	private static final String RESTART_N = "N";
	
	private final InputReader reader;
	
	private boolean running;
	
	public GameTemplate(InputReader reader) {
		this.reader = reader;
	}
	
	protected boolean isRunning() {
		return this.running;
	}
	
	protected void startGame() {
		this.running = true;
	}
	
	protected void endGame() {
		this.running = false;
	}
	
	/** 다시 시작 여부 */
	protected boolean restart() {
		return this.reader.readBoolean(RESTART_PROMPT, RESTART_Y, RESTART_N);
	}
	
	/** 초기화 */
	protected abstract void init();
	
	/** 화면 출력 */
	protected abstract void render();
}
