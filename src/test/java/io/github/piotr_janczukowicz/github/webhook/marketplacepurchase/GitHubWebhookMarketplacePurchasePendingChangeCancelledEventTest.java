package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookMarketplacePurchasePendingChangeCancelledEventTest {

    private static GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder valid() {
        return GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder.builder(
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchasePendingChangeCancelledEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("effectiveDate", valid().effectiveDate(null)),
                Arguments.of("marketplacePurchase", valid().marketplacePurchase(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookMarketplacePurchasePendingChangeCancelledEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
