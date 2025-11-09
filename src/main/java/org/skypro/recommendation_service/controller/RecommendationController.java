package org.skypro.recommendation_service.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.skypro.recommendation_service.dto.Recommendation;
import org.skypro.recommendation_service.dto.RecommendationResponse;
import org.skypro.recommendation_service.service.RecommendationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/recommendation")
@Tag(name = "Recommendation API", description = "API для получения рекомендаций по банковским продуктам")
public class RecommendationController {

    private static final Logger logger = LoggerFactory.getLogger(RecommendationController.class);

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @Operation(
            summary = "Получить рекомендации по продуктам для пользователя",
            description = "Возвращает список рекомендованных банковских продуктов для указанного пользователя"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешный возврат списка рекомендаций"),
            @ApiResponse(responseCode = "400", description = "Неверный формат UUID пользователя"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/{user_id}")
    public ResponseEntity<RecommendationResponse> getRecommendations(
            @Parameter(description = "UUID пользователя", example = "cd515076-5d8a-44be-930e-8d4fcb79f42d")
            @PathVariable("user_id") UUID userId) {

        logger.info("Received recommendation request for user: {}", userId);

        try {
            List<Recommendation> recommendations = recommendationService.getRecommendationsForUser(userId);
            RecommendationResponse response = new RecommendationResponse(userId, recommendations);

            logger.info("Returning {} recommendations for user: {}", recommendations.size(), userId);

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            logger.warn("Invalid user ID format: {}", userId);
            // Возвращаем ответ с пустым массивом рекомендаций, как требует спецификация
            RecommendationResponse response = new RecommendationResponse(userId, List.of());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error processing recommendation request for user: {}", userId, e);
            // Даже при ошибке возвращаем структуру с пустым массивом
            RecommendationResponse response = new RecommendationResponse(userId, List.of());
            return ResponseEntity.ok(response);
        }
    }

}