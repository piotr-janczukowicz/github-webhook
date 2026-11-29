package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProjectsV2Item(
        long id,
        @Nullable String nodeId,
        @Nullable String projectNodeId,
        String contentNodeId,
        GitHubWebhookProjectsV2ItemContentType contentType,
        @Nullable GitHubWebhookSimpleUser creator,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant archivedAt) {
    public GitHubWebhookProjectsV2Item {
        requireNonNull(contentNodeId, "contentNodeId");
        requireNonNull(contentType, "contentType");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
