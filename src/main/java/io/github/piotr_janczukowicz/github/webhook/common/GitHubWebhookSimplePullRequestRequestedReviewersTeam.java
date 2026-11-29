package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookSimplePullRequestRequestedReviewersTeam(
        @Nullable Boolean deleted,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String htmlUrl,
        long id,
        String membersUrl,
        String name,
        String nodeId,
        @Nullable GitHubWebhookTeamParent parent,
        String permission,
        GitHubWebhookTeamPrivacy privacy,
        String repositoriesUrl,
        String slug,
        String url) {
    public GitHubWebhookSimplePullRequestRequestedReviewersTeam {
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(membersUrl, "membersUrl");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(permission, "permission");
        requireNonNull(privacy, "privacy");
        requireNonNull(repositoriesUrl, "repositoriesUrl");
        requireNonNull(slug, "slug");
        requireNonNull(url, "url");
    }
}
