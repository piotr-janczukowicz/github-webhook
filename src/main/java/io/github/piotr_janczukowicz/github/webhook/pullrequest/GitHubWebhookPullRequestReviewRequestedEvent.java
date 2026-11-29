package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubWebhookPullRequestReviewRequestedRequestedReviewerEvent.class),
    @JsonSubTypes.Type(GitHubWebhookPullRequestReviewRequestedRequestedTeamEvent.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubWebhookPullRequestReviewRequestedEventUnknown.class)
public sealed interface GitHubWebhookPullRequestReviewRequestedEvent extends GitHubWebhookPullRequestEvent
        permits GitHubWebhookPullRequestReviewRequestedRequestedReviewerEvent,
                GitHubWebhookPullRequestReviewRequestedRequestedTeamEvent,
                GitHubWebhookPullRequestReviewRequestedEventUnknown {}
