package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.OffsetDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSimpleCommit(
        GitHubWebhookCommitter author,
        GitHubWebhookCommitter committer,
        String id,
        String message,

        OffsetDateTime timestamp,

        String treeId) {
    public GitHubWebhookSimpleCommit {
        requireNonNull(author, "author");
        requireNonNull(committer, "committer");
        requireNonNull(id, "id");
        requireNonNull(message, "message");
        requireNonNull(timestamp, "timestamp");
        requireNonNull(treeId, "treeId");
    }
}
