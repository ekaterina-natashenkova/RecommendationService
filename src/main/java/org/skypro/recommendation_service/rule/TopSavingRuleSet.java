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
public class TopSavingRuleSet implements RecommendationRuleSet {

    private final ProductRepository productRepository;

    private static final String PRODUCT_ID = "59efc529-2fff-41af-baff-90ccd7402925";
    private static final String PRODUCT_NAME = "Top Saving";
    private static final String PRODUCT_DESCRIPTION = "Откройте свою собственную «Копилку» с нашим банком! " +
            "«Копилка» — это уникальный банковский инструмент, который поможет вам легко и удобно накапливать деньги на важные цели. " +
            "Больше никаких забытых чеков и потерянных квитанций — всё под контролем!\n" +
            "\n" + "Преимущества «Копилки»:\n" +
            "\n" + "Накопление средств на конкретные цели. Установите лимит и срок накопления, и банк будет автоматически переводить определенную сумму на ваш счет.\n" +
            "\n" + "Прозрачность и контроль. Отслеживайте свои доходы и расходы, контролируйте процесс накопления и корректируйте стратегию при необходимости.\n" +
            "\n" + "Безопасность и надежность. Ваши средства находятся под защитой банка, а доступ к ним возможен только через мобильное приложение или интернет-банкинг.\n" +
            "\n" + "Начните использовать «Копилку» уже сегодня и станьте ближе к своим финансовым целям!";

    @Override
    public Optional<Recommendation> check(UUID userId) {
        log.debug("Checking TopSaving rules for user: {}", userId);

        // Правило 1: Пользователь использует как минимум один продукт с типом DEBIT
        boolean usesDebit = productRepository.usesProductType(userId, "DEBIT");
        if (!usesDebit) {
            log.debug("User {} does not use DEBIT products - skipping TopSaving", userId);
            return Optional.empty();
        }

        // Правило 2: Сумма пополнений по DEBIT >= 50,000 ИЛИ по SAVING >= 50,000
        Double debitDeposits = productRepository.getTransactionSumByProductTypeAndOperation(
                userId, "DEBIT", "DEPOSIT");
        Double savingDeposits = productRepository.getTransactionSumByProductTypeAndOperation(
                userId, "SAVING", "DEPOSIT");

        boolean depositsCondition = (debitDeposits != null && debitDeposits >= 50000.0) ||
                (savingDeposits != null && savingDeposits >= 50000.0);

        // Правило 3: Сумма пополнений по DEBIT > суммы трат по DEBIT
        Double debitSpends = productRepository.getTransactionSumByProductTypeAndOperation(
                userId, "DEBIT", "WITHDRAWAL");
        boolean debitPositiveBalance = debitDeposits != null && debitSpends != null &&
                debitDeposits > debitSpends;

        log.debug("TopSaving rules for user {}: depositsCondition={}, debitPositiveBalance={} " +
                        "(debitDeposits={}, savingDeposits={}, debitSpends={})",
                userId, depositsCondition, debitPositiveBalance,
                debitDeposits, savingDeposits, debitSpends);

        if (depositsCondition && debitPositiveBalance) {
            log.info("User {} qualifies for TopSaving recommendation", userId);
            return Optional.of(new Recommendation(PRODUCT_NAME, PRODUCT_ID, PRODUCT_DESCRIPTION));
        }

        log.debug("User {} does not qualify for TopSaving recommendation", userId);
        return Optional.empty();
    }

    @Override
    public int getOrder() {
        return 2;
    }

}