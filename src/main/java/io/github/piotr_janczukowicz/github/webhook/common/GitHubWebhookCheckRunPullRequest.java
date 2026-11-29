package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCheckRunPullRequest(
        long id,
        int number,
        String url,
        GitHubWebhookCheckRunPullRequestBase head,
        GitHubWebhookCheckRunPullRequestBase base) {
    public GitHubWebhookCheckRunPullRequest {
        requireNonNull(url, "url");
        requireNonNull(head, "head");
        requireNonNull(base, "base");
    }
}
