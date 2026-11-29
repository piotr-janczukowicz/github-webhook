package io.github.piotr_janczukowicz.github.webhook.workflowrun;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCheckRunPullRequestBase;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookWorkflowRunPullRequest(
        GitHubWebhookCheckRunPullRequestBase base,
        GitHubWebhookCheckRunPullRequestBase head,
        long id,
        double number,
        String url) {
    public GitHubWebhookWorkflowRunPullRequest {
        requireNonNull(base, "base");
        requireNonNull(head, "head");
        requireNonNull(url, "url");
    }
}
