package io.github.piotr_janczukowicz.github.webhook.installationtarget;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookInstallationTargetRenamedAccount(
        @Nullable Instant archivedAt,

        String avatarUrl,

        @Nullable Instant createdAt,

        @Nullable String eventsUrl,
        @Nullable Integer followers,
        @Nullable String followersUrl,
        @Nullable Integer following,
        @Nullable String followingUrl,
        @Nullable String gistsUrl,
        @Nullable String gravatarId,
        @Nullable Boolean hasOrganizationProjects,
        @Nullable Boolean hasRepositoryProjects,
        @Nullable String hooksUrl,
        String htmlUrl,
        long id,
        @Nullable Boolean isVerified,
        @Nullable String issuesUrl,
        @Nullable String login,
        @Nullable String membersUrl,
        @Nullable String name,
        String nodeId,
        @Nullable String organizationsUrl,
        @Nullable Integer publicGists,
        @Nullable String publicMembersUrl,
        @Nullable Integer publicRepos,
        @Nullable String receivedEventsUrl,
        @Nullable String reposUrl,
        @Nullable Boolean siteAdmin,
        @Nullable String slug,
        @Nullable String starredUrl,
        @Nullable String subscriptionsUrl,
        @Nullable String type,

        @Nullable Instant updatedAt,

        @Nullable String url,
        @Nullable String userViewType) {
    public GitHubWebhookInstallationTargetRenamedAccount {
        requireNonNull(avatarUrl, "avatarUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
    }
}
