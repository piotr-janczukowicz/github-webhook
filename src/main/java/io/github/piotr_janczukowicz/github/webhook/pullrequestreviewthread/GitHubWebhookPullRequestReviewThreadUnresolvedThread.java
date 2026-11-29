package io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookReviewComment;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWebhookPullRequestReviewThreadUnresolvedThread(
        List<GitHubWebhookReviewComment> comments, String nodeId) {
    public GitHubWebhookPullRequestReviewThreadUnresolvedThread {
        requireNonNull(comments, "comments");
        requireNonNull(nodeId, "nodeId");
    }
}
