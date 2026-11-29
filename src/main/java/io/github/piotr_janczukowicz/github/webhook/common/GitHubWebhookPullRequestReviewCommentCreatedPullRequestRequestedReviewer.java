package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubWebhookIssueAssignee.class),
    @JsonSubTypes.Type(GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam.class)
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION,
        defaultImpl = GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewerUnknown.class)
public sealed interface GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewer
        permits GitHubWebhookIssueAssignee,
                GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewersTeam,
                GitHubWebhookPullRequestReviewCommentCreatedPullRequestRequestedReviewerUnknown {}
