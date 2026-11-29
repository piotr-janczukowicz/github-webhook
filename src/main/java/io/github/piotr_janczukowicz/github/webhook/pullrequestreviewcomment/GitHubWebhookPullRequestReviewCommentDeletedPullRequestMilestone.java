package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestReviewCommentDeletedPullRequestMilestone(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        int closedIssues,
        Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubWebhookUser creator,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant dueOn,
        String htmlUrl,
        long id,
        String labelsUrl,
        String nodeId,
        int number,
        int openIssues,
        GitHubWebhookMilestoneState state,
        String title,
        Instant updatedAt,
        String url) {
    public GitHubWebhookPullRequestReviewCommentDeletedPullRequestMilestone {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(labelsUrl, "labelsUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(state, "state");
        requireNonNull(title, "title");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
