package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestEditedChangesBase(
        GitHubWebhookIssuesEditedChangesBody ref, GitHubWebhookIssuesEditedChangesBody sha) {
    public GitHubWebhookPullRequestEditedChangesBase {
        requireNonNull(ref, "ref");
        requireNonNull(sha, "sha");
    }
}
