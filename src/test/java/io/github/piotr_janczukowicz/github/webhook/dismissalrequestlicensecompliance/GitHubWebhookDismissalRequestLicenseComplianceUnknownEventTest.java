package io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookDismissalRequestLicenseComplianceUnknownEventTest {

    @Test
    void constructor_shouldKeepActionAndPayload() {
        final GitHubWebhookDismissalRequestLicenseComplianceUnknownEvent event =
                new GitHubWebhookDismissalRequestLicenseComplianceUnknownEvent("future", Map.of("key", "value"));

        assertThat(event.action()).isEqualTo("future");
        assertThat(event.payload()).containsEntry("key", "value");
    }

    @Test
    void constructor_shouldRefuseNull_whenPayloadIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookDismissalRequestLicenseComplianceUnknownEvent("future", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
    }

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenPayloadHoldsValues() {
        final GitHubWebhookDismissalRequestLicenseComplianceUnknownEvent event =
                new GitHubWebhookDismissalRequestLicenseComplianceUnknownEvent("future", Map.of("key", "secret-value"));

        assertThat(event.toString())
                .contains("GitHubWebhookDismissalRequestLicenseComplianceUnknownEvent", "future", "key")
                .doesNotContain("secret-value");
    }
}
