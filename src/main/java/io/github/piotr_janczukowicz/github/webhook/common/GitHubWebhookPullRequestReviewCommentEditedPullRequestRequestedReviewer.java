package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitHubWebhookUser.class), @JsonSubTypes.Type(GitHubWebhookTeam.class)})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION,
        defaultImpl = GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewerUnknown.class)
public sealed interface GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewer
        permits GitHubWebhookUser,
                GitHubWebhookTeam,
                GitHubWebhookPullRequestReviewCommentEditedPullRequestRequestedReviewerUnknown {}
