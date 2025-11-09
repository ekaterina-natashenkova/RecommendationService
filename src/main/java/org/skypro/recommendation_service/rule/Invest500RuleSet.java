package org.skypro.recommendation_service.rule;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.skypro.recommendation_service.dto.Recommendation;
import org.skypro.recommendation_service.repository.ProductRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class Invest500RuleSet implements RecommendationRuleSet {

    private final ProductRepository productRepository;

    // Константы продукта
    private static final String PRODUCT_ID = "147f6a0f-3b91-413b-ab99-87f081d60d5a";
    private static final String PRODUCT_NAME = "Invest 500";
    private static final String PRODUCT_DESCRIPTION = "Откройте свой путь к успеху с индивидуальным инвестиционным счетом (ИИС) от нашего банка! " +
            "Воспользуйтесь налоговыми льготами и начните инвестировать с умом. " +
            "Пополните счет до конца года и получите выгоду в виде вычета на взнос в следующем налоговом периоде. " +
            "Не упустите возможность разнообразить свой портфель, снизить риски и следить за актуальными рыночными тенденциями. " +
            "Откройте ИИС сегодня и станьте ближе к финансовой независимости!";

    @Override
    public Optional<Recommendation> check(UUID userId) {
        log.debug("Checking Invest500 rules for user: {}", userId);

        // Правило 1: Пользователь использует как минимум один продукт с типом DEBIT
        boolean usesDebit = productRepository.usesProductType(userId, "DEBIT");

        // Правило 2: Пользователь не использует продукты с типом INVEST
        boolean notUsesInvest = !productRepository.usesProductType(userId, "INVEST");

        // Правило 3: Сумма пополнений продуктов с типом SAVING больше 1000 ₽
        Double savingDeposits = productRepository.getTransactionSumByProductTypeAndOperation(
                userId, "SAVING", "DEPOSIT");
        boolean savingDepositsOver1000 = savingDeposits != null && savingDeposits > 1000.0;

        log.debug("Invest500 rules for user {}: usesDebit={}, notUsesInvest={}, savingDepositsOver1000={} (savingDeposits={})",
                userId, usesDebit, notUsesInvest, savingDepositsOver1000, savingDeposits);

        // Все правила должны выполняться
        if (usesDebit && notUsesInvest && savingDepositsOver1000) {
            log.info("User {} qualifies for Invest500 recommendation", userId);
            return Optional.of(new Recommendation(PRODUCT_NAME, PRODUCT_ID, PRODUCT_DESCRIPTION));
        }

        log.debug("User {} does not qualify for Invest500 recommendation", userId);
        return Optional.empty();
    }

    @Override
    public int getOrder() {
        return 1;
    }

}