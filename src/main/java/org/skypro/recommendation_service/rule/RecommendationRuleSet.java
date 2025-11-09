package org.skypro.recommendation_service.rule;

import org.skypro.recommendation_service.dto.Recommendation;

import java.util.Optional;
import java.util.UUID;

public interface RecommendationRuleSet {

    /**
     * Проверяет, подходит ли пользователь под правило рекомендации.
     *
     * @param userId ID пользователя
     * @return Recommendation в Optional, если правило выполняется,
     *         иначе Optional.empty()
     */
    Optional<Recommendation> check(UUID userId);

    /**
     * Возвращает порядок выполнения правила (для возможной оптимизации)
     */
    default int getOrder() {
        return 0;
    }

}
