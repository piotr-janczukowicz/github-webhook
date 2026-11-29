package io.github.piotr_janczukowicz.github.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookDiscussion(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String activeLockReason,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant answerChosenAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser answerChosenBy,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String answerHtmlUrl,
        @Nullable GitHubWebhookIssueAuthorAssociation authorAssociation,
        String body,
        GitHubWebhookDiscussionCategory category,
        int comments,
        Instant createdAt,
        String htmlUrl,
        long id,
        boolean locked,
        String nodeId,
        int number,
        @Nullable GitHubWebhookReactions reactions,
        String repositoryUrl,
        GitHubWebhookDiscussionState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookDiscussionStateReason stateReason,
        @Nullable String timelineUrl,
        String title,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser user,
        @Nullable List<GitHubWebhookPullRequestLabeledLabel> labels) {
    public GitHubWebhookDiscussion {
        requireNonNull(body, "body");
        requireNonNull(category, "category");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(repositoryUrl, "repositoryUrl");
        requireNonNull(state, "state");
        requireNonNull(title, "title");
        requireNonNull(updatedAt, "updatedAt");
    }
}
