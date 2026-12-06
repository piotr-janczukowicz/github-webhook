package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookSecretScanningPublicMonitoringAlertUnknownEventTest {

    @Test
    void constructor_shouldKeepActionAndPayload() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertUnknownEvent event =
                new GitHubWebhookSecretScanningPublicMonitoringAlertUnknownEvent("future", Map.of("key", "value"));

        assertThat(event.action()).isEqualTo("future");
        assertThat(event.payload()).containsEntry("key", "value");
    }

    @Test
    void constructor_shouldRefuseNull_whenPayloadIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookSecretScanningPublicMonitoringAlertUnknownEvent("future", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
    }

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenPayloadHoldsValues() {
        final GitHubWebhookSecretScanningPublicMonitoringAlertUnknownEvent event =
                new GitHubWebhookSecretScanningPublicMonitoringAlertUnknownEvent(
                        "future", Map.of("key", "secret-value"));

        assertThat(event.toString())
                .contains("GitHubWebhookSecretScanningPublicMonitoringAlertUnknownEvent", "future", "key")
                .doesNotContain("secret-value");
    }
}
