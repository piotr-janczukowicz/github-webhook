package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookSponsorshipEditedSponsorshipTest {

    private static GitHubWebhookSponsorshipEditedSponsorshipBuilder valid() {
        return GitHubWebhookSponsorshipEditedSponsorshipBuilder.builder(
                SponsorshipCatalogFixtures.webhookSponsorshipEditedSponsorship());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("privacyLevel", valid().privacyLevel(null)),
                Arguments.of("tier", valid().tier(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookSponsorshipEditedSponsorshipBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
