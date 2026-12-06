package io.github.piotr_janczukowicz.github.webhook.githubappauthorization;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWebhookGithubAppAuthorizationUnknownEvent(
        @Nullable String action, Map<String, Object> payload) implements GitHubWebhookGithubAppAuthorizationEvent {
    public GitHubWebhookGithubAppAuthorizationUnknownEvent {
        requireNonNull(payload, "payload");
    }

    /**
     * Describes the event by its action and the keys of its payload, with no value, so that logging it does not write
     * the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "GitHubWebhookGithubAppAuthorizationUnknownEvent[action=" + action + ", payloadKeys=" + payload.keySet()
                + "]";
    }
}
