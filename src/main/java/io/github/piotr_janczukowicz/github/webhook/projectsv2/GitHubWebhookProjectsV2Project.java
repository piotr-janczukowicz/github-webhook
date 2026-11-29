package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectsV2StatusUpdate;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookProjectsV2Project(
        long id,
        String nodeId,
        GitHubWebhookSimpleUser owner,
        GitHubWebhookSimpleUser creator,
        String title,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @JsonProperty("public") boolean publicValue,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        Instant createdAt,
        Instant updatedAt,
        int number,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String shortDescription,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant deletedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleUser deletedBy,
        @Nullable GitHubWebhookMilestoneState state,
        @Nullable GitHubWebhookProjectsV2StatusUpdate latestStatusUpdate,
        @Nullable Boolean isTemplate) {
    public GitHubWebhookProjectsV2Project {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(owner, "owner");
        requireNonNull(creator, "creator");
        requireNonNull(title, "title");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
