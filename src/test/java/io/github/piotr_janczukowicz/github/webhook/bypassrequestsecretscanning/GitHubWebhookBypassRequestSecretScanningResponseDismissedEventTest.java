package io.github.piotr_janczukowicz.github.webhook.bypassrequestsecretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookBypassRequestSecretScanningResponseDismissedEventTest {

    private static GitHubWebhookBypassRequestSecretScanningResponseDismissedEventBuilder valid() {
        return GitHubWebhookBypassRequestSecretScanningResponseDismissedEventBuilder.builder(
                BypassRequestSecretScanningCatalogFixtures.webhookBypassRequestSecretScanningResponseDismissedEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("exemptionRequest", valid().exemptionRequest(null)),
                Arguments.of("exemptionResponse", valid().exemptionResponse(null)),
                Arguments.of("sender", valid().sender(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubWebhookBypassRequestSecretScanningResponseDismissedEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
