package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookIssuePerformedViaGithubApp(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @Nullable List<GitHubWebhookAppEvent> events,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String externalUrl,
        String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long id,
        String name,
        String nodeId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser owner,
        @Nullable GitHubWebhookIssuesLockedIssuePerformedViaGithubAppPermissions permissions,
        @Nullable String slug,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt) {
    public GitHubWebhookIssuePerformedViaGithubApp {
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
    }
}
