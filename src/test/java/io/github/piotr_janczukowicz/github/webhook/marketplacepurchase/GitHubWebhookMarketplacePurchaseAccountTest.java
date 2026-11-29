package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookMarketplacePurchaseAccountTest {

    private static GitHubWebhookMarketplacePurchaseAccountBuilder valid() {
        return GitHubWebhookMarketplacePurchaseAccountBuilder.builder(
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchaseAccount());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("login", valid().login(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("type", valid().type(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookMarketplacePurchaseAccountBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
