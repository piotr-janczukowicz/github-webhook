package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWebhookPublicMonitoringAlertWebhookTest {

    private static GitHubWebhookPublicMonitoringAlertWebhookBuilder valid() {
        return GitHubWebhookPublicMonitoringAlertWebhookBuilder.builder(
                SecretScanningPublicMonitoringAlertCatalogFixtures.webhookPublicMonitoringAlertWebhook());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("secretType", valid().secretType(null)),
                Arguments.of("secretTypeDisplayName", valid().secretTypeDisplayName(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("validity", valid().validity(null)),
                Arguments.of("attribution", valid().attribution(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWebhookPublicMonitoringAlertWebhookBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
