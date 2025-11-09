package org.skypro.recommendation_service.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class ProductRepository {

    private final JdbcTemplate jdbcTemplate;

    /**
     * Проверяет, использует ли пользователь продукт определенного типа
     */
    public boolean usesProductType(UUID userId, String productType) {
        String sql = """
            SELECT EXISTS(
                SELECT 1 FROM TRANSACTIONS t
                INNER JOIN PRODUCTS p ON t.PRODUCT_ID = p.ID
                WHERE t.USER_ID = ? AND p.TYPE = ?
            )
            """;
        return Boolean.TRUE.equals(jdbcTemplate.queryForObject(sql, Boolean.class, userId, productType));
    }

    /**
     * Получает сумму операций по типу продукта и типу операции
     */
    public Double getTransactionSumByProductTypeAndOperation(
            UUID userId, String productType, String operationType) {
        String sql = """
            SELECT COALESCE(SUM(t.AMOUNT), 0) 
            FROM TRANSACTIONS t
            INNER JOIN PRODUCTS p ON t.PRODUCT_ID = p.ID
            WHERE t.USER_ID = ? AND p.TYPE = ? AND t.TYPE = ?
            """;
        return jdbcTemplate.queryForObject(sql, Double.class, userId, productType, operationType);
    }

    /**
     * Получает сумму операций по типу продукта (все операции)
     */
    public Double getTransactionSumByProductType(UUID userId, String productType) {
        String sql = """
            SELECT COALESCE(SUM(t.AMOUNT), 0) 
            FROM TRANSACTIONS t
            INNER JOIN PRODUCTS p ON t.PRODUCT_ID = p.ID
            WHERE t.USER_ID = ? AND p.TYPE = ?
            """;
        return jdbcTemplate.queryForObject(sql, Double.class, userId, productType);
    }

}