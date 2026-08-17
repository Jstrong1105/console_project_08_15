package console_project_2026_08_15.domain.game.poker;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import console_project_2026_08_15.domain.card.CardOrder;


/**
 * 족보 판독에 필요한 정보를 담은레코드
 */
record HandData(Map<CardOrder, Integer> rankCount
			  , Map<Integer, Integer> groupCount, List<CardOrder> rankOrder
			  , boolean flush, List<CardOrder> flushOrder) {
	HandData{
		Objects.requireNonNull(rankCount);
		Objects.requireNonNull(groupCount);
		Objects.requireNonNull(rankOrder);
		Objects.requireNonNull(flushOrder);
	}
}