package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseTest {

    private static GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder valid() {
        return GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder.builder(
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseCancelledPreviousMarketplacePurchase());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("account", valid().account(null)),
                Arguments.of("billingCycle", valid().billingCycle(null)),
                Arguments.of("plan", valid().plan(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookMarketplacePurchaseCancelledPreviousMarketplacePurchaseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
