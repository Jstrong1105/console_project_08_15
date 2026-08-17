package console_project_2026_08_15.main;

import java.util.function.Function;

import console_project_2026_08_15.common.io.GameIO;
import console_project_2026_08_15.domain.GameApp;
import console_project_2026_08_15.domain.game.memory.MemoryGameFactory;
import console_project_2026_08_15.domain.game.minesweeper.MinesweeperFactory;
import console_project_2026_08_15.domain.game.poker.PokerGambleFactory;

/**
 * 각각의 게임들 모음
 */
public enum GameMenu {
	
	MINESWEEPER("지뢰찾기","지뢰를 피하세요.", (io) -> new MinesweeperFactory(io).getGame())
	, POKERGAMBLE("포커겜블","목표 코인을 달성하세요", (io) -> new PokerGambleFactory(io).getGame())
	, MEMORY_GAME("기억력 게임","같은 카드를 찾으세요", (io) -> new MemoryGameFactory(io).getGame())
	;
	
	private final String gameName;
	private final String gameDescription;
	private final Function<GameIO,GameApp> factory;
	
	private GameMenu(String gameName, String gameDescription, Function<GameIO,GameApp> factory) {
		this.gameName = gameName;
		this.gameDescription = gameDescription;
		this.factory = factory;
	}
	
	public String getGameName() {
		return gameName;
	}
	
	public String getGameDescription() {
		return gameDescription;
	}
	
	public GameApp getGame(GameIO io) {
		return factory.apply(io);
	}
}