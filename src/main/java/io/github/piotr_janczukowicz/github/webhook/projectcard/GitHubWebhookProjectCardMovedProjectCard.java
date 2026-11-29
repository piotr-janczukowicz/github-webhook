package io.github.piotr_janczukowicz.github.webhook.projectcard;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssueAssignee;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProjectCardMovedProjectCard(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long afterId,
        boolean archived,
        long columnId,
        String columnUrl,
        @Nullable String contentUrl,

        Instant createdAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookIssueAssignee creator,
        long id,
        String nodeId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String note,
        String projectUrl,

        Instant updatedAt,

        String url) {
    public GitHubWebhookProjectCardMovedProjectCard {
        requireNonNull(columnUrl, "columnUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(projectUrl, "projectUrl");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
