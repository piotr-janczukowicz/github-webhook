package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookSponsorshipPendingTierChangeEventTest {

    private static GitHubWebhookSponsorshipPendingTierChangeEventBuilder valid() {
        return GitHubWebhookSponsorshipPendingTierChangeEventBuilder.builder(
                SponsorshipCatalogFixtures.webhookSponsorshipPendingTierChangeEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("changes", valid().changes(null)),
                Arguments.of("sender", valid().sender(null)),
                Arguments.of("sponsorship", valid().sponsorship(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookSponsorshipPendingTierChangeEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
