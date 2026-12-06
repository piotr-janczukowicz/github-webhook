package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder {

    private String discussionBodyUrl;

    private GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder() {}

    public static GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder builder() {
        return new GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder();
    }

    public static GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder builder(final GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrl from) {
        return new GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder()
                .discussionBodyUrl(from.discussionBodyUrl());
    }

    public GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrlBuilder discussionBodyUrl(final String discussionBodyUrl) {
        this.discussionBodyUrl = discussionBodyUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrl build() {
        return new GitHubWebhookWebhookAttributionDiscussionBodyDiscussionBodyUrl(discussionBodyUrl);
    }
}
