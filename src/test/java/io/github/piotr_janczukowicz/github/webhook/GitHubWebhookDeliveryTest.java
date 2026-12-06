package io.github.piotr_janczukowicz.github.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookDeliveryTest {

    @Test
    void constructor_shouldRefuseNull_whenEventIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookDelivery("push", null, null, Map.of(), null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("event");
    }

    @Test
    void constructor_shouldRefuseNull_whenPayloadIsNull() {
        final GitHubWebhookEvent event = new GitHubWebhookUnknownEvent(null, Map.of());

        final Throwable thrown = catchThrowable(() -> new GitHubWebhookDelivery("push", null, event, null, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
    }

    @Test
    void toString_shouldNameTheEventAndThePayloadKeysWithoutValues_whenThePayloadHoldsASecret() {
        final Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("zen", "ghp_SECRETVALUE1234567890");
        payload.put("hook", Map.of("secret", "ghp_NESTEDSECRET1234567890"));
        final GitHubWebhookEvent event = new GitHubWebhookUnknownEvent("ping", payload);

        final String text = new GitHubWebhookDelivery("ping", "id-1", event, payload, null).toString();

        assertThat(text)
                .isEqualTo("GitHubWebhookDelivery[eventName=ping, payloadKeys=[zen, hook]]")
                .doesNotContain("SECRET");
    }
}
