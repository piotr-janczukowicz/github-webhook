package io.github.piotr_janczukowicz.github.webhook.project;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProject(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String body,
        String columnsUrl,
        Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser creator,
        String htmlUrl,
        long id,
        String name,
        String nodeId,
        int number,
        String ownerUrl,
        GitHubWebhookMilestoneState state,
        Instant updatedAt,
        String url) {
    public GitHubWebhookProject {
        requireNonNull(columnsUrl, "columnsUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(ownerUrl, "ownerUrl");
        requireNonNull(state, "state");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
