package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookPullRequestReviewCommentLinks(
        GitHubWebhookLink html, GitHubWebhookLink pullRequest, GitHubWebhookLink self) {
    public GitHubWebhookPullRequestReviewCommentLinks {
        requireNonNull(html, "html");
        requireNonNull(pullRequest, "pullRequest");
        requireNonNull(self, "self");
    }
}
