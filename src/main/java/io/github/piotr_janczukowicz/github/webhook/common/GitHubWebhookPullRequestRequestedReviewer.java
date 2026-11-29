package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubWebhookUser.class),
    @JsonSubTypes.Type(GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubWebhookPullRequestRequestedReviewerUnknown.class)
public sealed interface GitHubWebhookPullRequestRequestedReviewer
        permits GitHubWebhookUser,
                GitHubWebhookPullRequestLockedPullRequestRequestedReviewersTeam,
                GitHubWebhookPullRequestRequestedReviewerUnknown {}
