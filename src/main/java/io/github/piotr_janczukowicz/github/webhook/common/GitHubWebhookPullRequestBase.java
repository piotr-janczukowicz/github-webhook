package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookPullRequestBase(
        String label, String ref, GitHubWebhookRepository repo, String sha, GitHubWebhookSimpleUser user) {
    public GitHubWebhookPullRequestBase {
        requireNonNull(label, "label");
        requireNonNull(ref, "ref");
        requireNonNull(repo, "repo");
        requireNonNull(sha, "sha");
        requireNonNull(user, "user");
    }
}
