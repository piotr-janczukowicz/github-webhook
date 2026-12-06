package io.github.piotr_janczukowicz.github.webhook.repositoryruleset;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookReviewer(long id, GitHubWebhookReviewerType type) {
    public GitHubWebhookReviewer {
        requireNonNull(type, "type");
    }
}
