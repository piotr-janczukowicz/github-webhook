package io.github.piotr_janczukowicz.github.webhook.push;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookCommitter;
import java.time.OffsetDateTime;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookCommit(
        @Nullable List<String> added,
        GitHubWebhookCommitter author,
        GitHubWebhookCommitter committer,
        boolean distinct,
        String id,
        String message,
        @Nullable List<String> modified,
        @Nullable List<String> removed,

        OffsetDateTime timestamp,

        String treeId,
        String url) {
    public GitHubWebhookCommit {
        requireNonNull(author, "author");
        requireNonNull(committer, "committer");
        requireNonNull(id, "id");
        requireNonNull(message, "message");
        requireNonNull(timestamp, "timestamp");
        requireNonNull(treeId, "treeId");
        requireNonNull(url, "url");
    }
}
