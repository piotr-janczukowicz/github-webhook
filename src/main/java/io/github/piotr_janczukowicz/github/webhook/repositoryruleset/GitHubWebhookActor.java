package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookActor(long id, GitHubWebhookActorType type) {
    public GitHubWebhookActor {
        requireNonNull(type, "type");
    }
}
