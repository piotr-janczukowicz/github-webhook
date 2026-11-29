package io.github.piotr_janczukowicz.github.webhook.mergegroup;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import java.time.OffsetDateTime;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
@RecordBuilder
public record GitHubWebhookSimpleCommit(
        String id,
        String treeId,
        String message,

        OffsetDateTime timestamp,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleCommitAuthor author,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleCommitAuthor committer) {
    public GitHubWebhookSimpleCommit {
        requireNonNull(id, "id");
        requireNonNull(treeId, "treeId");
        requireNonNull(message, "message");
        requireNonNull(timestamp, "timestamp");
    }
}
