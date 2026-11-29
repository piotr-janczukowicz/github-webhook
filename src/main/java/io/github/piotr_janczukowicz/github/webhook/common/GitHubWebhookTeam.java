package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubWebhookTeam(
        @Nullable Boolean deleted,
        @Nullable String description,
        @Nullable String htmlUrl,
        long id,
        @Nullable String membersUrl,
        String name,
        @Nullable String nodeId,
        @Nullable GitHubWebhookTeamParent parent,
        @Nullable String permission,
        @Nullable GitHubWebhookTeamPrivacy privacy,
        @Nullable String repositoriesUrl,
        @Nullable String slug,
        @Nullable String url)
        implements GitHubWebhookPullRequestDequeuedPullRequestRequestedReviewer,
                GitHubWebhookPullRequestMilestonedPullRequestRequestedReviewer,
                GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewer,
                GitHubWebhookPullRequestReviewThreadUnresolvedPullRequestRequestedReviewer,
                GitHubWebhookSimplePullRequestRequestedReviewer {
    public GitHubWebhookTeam {
        requireNonNull(name, "name");
    }
}
