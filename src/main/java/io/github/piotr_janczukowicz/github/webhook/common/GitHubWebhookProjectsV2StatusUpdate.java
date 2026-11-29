package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProjectsV2StatusUpdate(
        long id,
        String nodeId,
        @Nullable String projectNodeId,
        @Nullable GitHubWebhookSimpleUser creator,
        Instant createdAt,
        Instant updatedAt,
        @Nullable GitHubWebhookProjectsV2StatusUpdateStatus status,
        @Nullable LocalDate startDate,
        @Nullable LocalDate targetDate,
        @Nullable String body) {
    public GitHubWebhookProjectsV2StatusUpdate {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
