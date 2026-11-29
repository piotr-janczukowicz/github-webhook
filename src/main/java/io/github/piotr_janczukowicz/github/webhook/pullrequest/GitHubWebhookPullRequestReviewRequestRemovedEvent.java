package io.github.piotr_janczukowicz.github.webhook.pullrequest;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEvent.class),
    @JsonSubTypes.Type(GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEvent.class)
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION,
        defaultImpl = GitHubWebhookPullRequestReviewRequestRemovedEventUnknown.class)
public sealed interface GitHubWebhookPullRequestReviewRequestRemovedEvent extends GitHubWebhookPullRequestEvent
        permits GitHubWebhookPullRequestReviewRequestRemovedRequestedReviewerEvent,
                GitHubWebhookPullRequestReviewRequestRemovedRequestedTeamEvent,
                GitHubWebhookPullRequestReviewRequestRemovedEventUnknown {}
