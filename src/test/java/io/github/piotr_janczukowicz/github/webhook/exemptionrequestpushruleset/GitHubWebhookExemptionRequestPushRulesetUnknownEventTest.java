package io.github.piotr_janczukowicz.github.webhook.exemptionrequestpushruleset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookExemptionRequestPushRulesetUnknownEventTest {

    @Test
    void constructor_shouldKeepActionAndPayload() {
        final GitHubWebhookExemptionRequestPushRulesetUnknownEvent event =
                new GitHubWebhookExemptionRequestPushRulesetUnknownEvent("future", Map.of("key", "value"));

        assertThat(event.action()).isEqualTo("future");
        assertThat(event.payload()).containsEntry("key", "value");
    }

    @Test
    void constructor_shouldRefuseNull_whenPayloadIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitHubWebhookExemptionRequestPushRulesetUnknownEvent("future", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
    }

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenPayloadHoldsValues() {
        final GitHubWebhookExemptionRequestPushRulesetUnknownEvent event =
                new GitHubWebhookExemptionRequestPushRulesetUnknownEvent("future", Map.of("key", "secret-value"));

        assertThat(event.toString())
                .contains("GitHubWebhookExemptionRequestPushRulesetUnknownEvent", "future", "key")
                .doesNotContain("secret-value");
    }
}
