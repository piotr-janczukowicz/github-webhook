package io.github.piotr_janczukowicz.github.webhook.status;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookStatusCommitValue(
        GitHubWebhookCommitter author,
        int commentCount,
        GitHubWebhookCommitter committer,
        String message,
        GitHubWebhookStatusCommitValueTree tree,
        String url,
        GitHubWebhookStatusCommitValueVerification verification) {
    public GitHubWebhookStatusCommitValue {
        requireNonNull(author, "author");
        requireNonNull(committer, "committer");
        requireNonNull(message, "message");
        requireNonNull(tree, "tree");
        requireNonNull(url, "url");
        requireNonNull(verification, "verification");
    }
}
