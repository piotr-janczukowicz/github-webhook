package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookPullRequestStackBase(String ref, String sha) {
    public GitHubWebhookPullRequestStackBase {
        requireNonNull(ref, "ref");
        requireNonNull(sha, "sha");
    }
}
