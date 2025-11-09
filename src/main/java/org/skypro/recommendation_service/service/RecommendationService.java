package org.skypro.recommendation_service.service;

import org.skypro.recommendation_service.dto.Recommendation;
import org.skypro.recommendation_service.rule.RecommendationRuleSet;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    private final List<RecommendationRuleSet> ruleSets;

    public RecommendationService(List<RecommendationRuleSet> ruleSets) {
        // Сортируем правила для возможной оптимизации выполнения
        this.ruleSets = ruleSets.stream()
                .sorted(Comparator.comparingInt(RecommendationRuleSet::getOrder))
                .collect(Collectors.toList());
    }

    public List<Recommendation> getRecommendationsForUser(UUID userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }

        return ruleSets.stream()
                .parallel() // Можно использовать параллельные потоки для производительности
                .map(rule -> rule.check(userId))
                .flatMap(Optional::stream)
                .collect(Collectors.toList());
    }

}