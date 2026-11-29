package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitHubWebhookUserWithoutViewType.class), @JsonSubTypes.Type(GitHubWebhookTeam.class)})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION,
        defaultImpl = GitHubWebhookPullRequestMilestonedPullRequestRequestedReviewerUnknown.class)
public sealed interface GitHubWebhookPullRequestMilestonedPullRequestRequestedReviewer
        permits GitHubWebhookUserWithoutViewType,
                GitHubWebhookTeam,
                GitHubWebhookPullRequestMilestonedPullRequestRequestedReviewerUnknown {}
