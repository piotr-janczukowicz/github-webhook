package io.github.piotr_janczukowicz.github.webhook.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookIssuesTransferredChanges(
        GitHubWebhookIssuesTransferredChangesNewIssue newIssue,
        GitHubWebhookIssuesTransferredChangesNewRepository newRepository) {
    public GitHubWebhookIssuesTransferredChanges {
        requireNonNull(newIssue, "newIssue");
        requireNonNull(newRepository, "newRepository");
    }
}
