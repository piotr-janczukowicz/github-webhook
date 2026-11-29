package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestLinks(
        GitHubWebhookLink comments,
        GitHubWebhookLink commits,
        GitHubWebhookLink statuses,
        GitHubWebhookLink html,
        GitHubWebhookLink issue,
        GitHubWebhookLink reviewComments,
        GitHubWebhookLink reviewComment,
        GitHubWebhookLink self) {
    public GitHubWebhookPullRequestLinks {
        requireNonNull(comments, "comments");
        requireNonNull(commits, "commits");
        requireNonNull(statuses, "statuses");
        requireNonNull(html, "html");
        requireNonNull(issue, "issue");
        requireNonNull(reviewComments, "reviewComments");
        requireNonNull(reviewComment, "reviewComment");
        requireNonNull(self, "self");
    }
}
