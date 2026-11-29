package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubWebhookIssueAssignee.class),
    @JsonSubTypes.Type(GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam.class)
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION,
        defaultImpl = GitHubWebhookPullRequestLockedPullRequestRequestedReviewerUnknown.class)
public sealed interface GitHubWebhookPullRequestLockedPullRequestRequestedReviewer
        permits GitHubWebhookIssueAssignee,
                GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam,
                GitHubWebhookPullRequestLockedPullRequestRequestedReviewerUnknown {}
