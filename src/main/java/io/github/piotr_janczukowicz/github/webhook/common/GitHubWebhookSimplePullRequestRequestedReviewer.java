package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitHubWebhookIssueAssignee.class), @JsonSubTypes.Type(GitHubWebhookTeam.class)})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION,
        defaultImpl = GitHubWebhookSimplePullRequestRequestedReviewerUnknown.class)
public sealed interface GitHubWebhookSimplePullRequestRequestedReviewer
        permits GitHubWebhookIssueAssignee, GitHubWebhookTeam, GitHubWebhookSimplePullRequestRequestedReviewerUnknown {}
