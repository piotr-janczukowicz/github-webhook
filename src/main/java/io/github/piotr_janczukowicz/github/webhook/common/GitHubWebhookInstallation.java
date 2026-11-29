package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookInstallation(
        long id,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookGitHubAppOwner account,
        GitHubWebhookInstallationRepositorySelection repositorySelection,
        String accessTokensUrl,
        String repositoriesUrl,
        String htmlUrl,
        long appId,
        @Nullable String clientId,
        long targetId,
        String targetType,
        GitHubWebhookAppPermissions permissions,
        List<String> events,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String singleFileName,
        @Nullable Boolean hasMultipleSingleFiles,
        @Nullable List<String> singleFilePaths,
        String appSlug,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookSimpleUser suspendedBy,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant suspendedAt,
        @Nullable String contactEmail) {
    public GitHubWebhookInstallation {
        requireNonNull(repositorySelection, "repositorySelection");
        requireNonNull(accessTokensUrl, "accessTokensUrl");
        requireNonNull(repositoriesUrl, "repositoriesUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(targetType, "targetType");
        requireNonNull(permissions, "permissions");
        requireNonNull(events, "events");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(appSlug, "appSlug");
    }
}
