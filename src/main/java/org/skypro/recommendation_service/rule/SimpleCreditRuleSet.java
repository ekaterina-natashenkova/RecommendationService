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
public class SimpleCreditRuleSet implements RecommendationRuleSet {

    private final ProductRepository productRepository;

    private static final String PRODUCT_ID = "ab138afb-f3ba-4a93-b74f-0fcee86d447f";
    private static final String PRODUCT_NAME = "Простой кредит";
    private static final String PRODUCT_DESCRIPTION = "Откройте мир выгодных кредитов с нами!\n" +
            "\n" + "Ищете способ быстро и без лишних хлопот получить нужную сумму? Тогда наш выгодный кредит — именно то, что вам нужно! Мы предлагаем низкие процентные ставки, гибкие условия и индивидуальный подход к каждому клиенту.\n" +
            "\n" + "Почему выбирают нас:\n" +
            "\n" + "Быстрое рассмотрение заявки. Мы ценим ваше время, поэтому процесс рассмотрения заявки занимает всего несколько часов.\n" +
            "\n" + "Удобное оформление. Подать заявку на кредит можно онлайн на нашем сайте или в мобильном приложении.\n" +
            "\n" + "Широкий выбор кредитных продуктов. Мы предлагаем кредиты на различные цели: покупку недвижимости, автомобиля, образование, лечение и многое другое.\n" +
            "\n" + "Не упустите возможность воспользоваться выгодными условиями кредитования от нашей компании!";

    @Override
    public Optional<Recommendation> check(UUID userId) {
        log.debug("Checking SimpleCredit rules for user: {}", userId);

        // Правило 1: Пользователь не использует продукты с типом CREDIT
        boolean notUsesCredit = !productRepository.usesProductType(userId, "CREDIT");
        if (!notUsesCredit) {
            log.debug("User {} uses CREDIT products - skipping SimpleCredit", userId);
            return Optional.empty();
        }

        // Правило 2: Сумма пополнений по DEBIT > суммы трат по DEBIT
        Double debitDeposits = productRepository.getTransactionSumByProductTypeAndOperation(
                userId, "DEBIT", "DEPOSIT");
        Double debitSpends = productRepository.getTransactionSumByProductTypeAndOperation(
                userId, "DEBIT", "WITHDRAWAL");
        boolean debitPositiveBalance = debitDeposits != null && debitSpends != null &&
                debitDeposits > debitSpends;

        // Правило 3: Сумма трат по DEBIT > 100,000 ₽
        boolean spendsOver100k = debitSpends != null && debitSpends > 100000.0;

        log.debug("SimpleCredit rules for user {}: debitPositiveBalance={}, spendsOver100k={} " +
                        "(debitDeposits={}, debitSpends={})",
                userId, debitPositiveBalance, spendsOver100k, debitDeposits, debitSpends);

        if (debitPositiveBalance && spendsOver100k) {
            log.info("User {} qualifies for SimpleCredit recommendation", userId);
            return Optional.of(new Recommendation(PRODUCT_NAME, PRODUCT_ID, PRODUCT_DESCRIPTION));
        }

        log.debug("User {} does not qualify for SimpleCredit recommendation", userId);
        return Optional.empty();
    }

    @Override
    public int getOrder() {
        return 3;
    }

}