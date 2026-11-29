package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookMarketplacePurchasePlanTest {

    private static GitHubWebhookMarketplacePurchasePlanBuilder valid() {
        return GitHubWebhookMarketplacePurchasePlanBuilder.builder(
                MarketplacePurchaseCatalogFixtures.webhookMarketplacePurchasePlan());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("bullets", valid().bullets(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("priceModel", valid().priceModel(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookMarketplacePurchasePlanBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
