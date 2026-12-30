package io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookCodeScanningAnalysisUnknownEventTest {

    @Test
    void constructor_shouldKeepActionAndPayload() {
        final GitHubWebhookCodeScanningAnalysisUnknownEvent event =
                new GitHubWebhookCodeScanningAnalysisUnknownEvent("future", Map.of("key", "value"));

        assertThat(event.action()).isEqualTo("future");
        assertThat(event.payload()).containsEntry("key", "value");
    }

    @Test
    void constructor_shouldRefuseNull_whenPayloadIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookCodeScanningAnalysisUnknownEvent("future", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
    }

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenPayloadHoldsValues() {
        final GitHubWebhookCodeScanningAnalysisUnknownEvent event =
                new GitHubWebhookCodeScanningAnalysisUnknownEvent("future", Map.of("key", "secret-value"));

        assertThat(event.toString())
                .contains("GitHubWebhookCodeScanningAnalysisUnknownEvent", "future", "key")
                .doesNotContain("secret-value");
    }
}
