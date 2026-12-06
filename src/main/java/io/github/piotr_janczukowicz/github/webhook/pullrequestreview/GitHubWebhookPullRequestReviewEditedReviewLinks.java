package io.github.piotr_janczukowicz.github.webhook.pullrequestreview;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookLink;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookPullRequestReviewEditedReviewLinks(GitHubWebhookLink html, GitHubWebhookLink pullRequest) {
    public GitHubWebhookPullRequestReviewEditedReviewLinks {
        requireNonNull(html, "html");
        requireNonNull(pullRequest, "pullRequest");
    }
}
