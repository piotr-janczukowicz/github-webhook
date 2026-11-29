package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookGitHubApp(
        long id,
        @Nullable String slug,
        String nodeId,
        @Nullable String clientId,
        GitHubWebhookGitHubAppOwner owner,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String externalUrl,
        String htmlUrl,
        Instant createdAt,
        Instant updatedAt,
        GitHubWebhookGitHubAppPermissions permissions,
        List<String> events,
        @Nullable Integer installationsCount) {
    public GitHubWebhookGitHubApp {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(owner, "owner");
        requireNonNull(name, "name");
        requireNonNull(externalUrl, "externalUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(permissions, "permissions");
        requireNonNull(events, "events");
    }
}
