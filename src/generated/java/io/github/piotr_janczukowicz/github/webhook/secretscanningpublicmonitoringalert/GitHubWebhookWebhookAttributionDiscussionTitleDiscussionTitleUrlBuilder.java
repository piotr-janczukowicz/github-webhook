package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlBuilder {

    private String discussionTitleUrl;

    private GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlBuilder() {}

    public static GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlBuilder builder() {
        return new GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlBuilder();
    }

    public static GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlBuilder builder(final GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrl from) {
        return new GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlBuilder()
                .discussionTitleUrl(from.discussionTitleUrl());
    }

    public GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrlBuilder discussionTitleUrl(final String discussionTitleUrl) {
        this.discussionTitleUrl = discussionTitleUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrl build() {
        return new GitHubWebhookWebhookAttributionDiscussionTitleDiscussionTitleUrl(discussionTitleUrl);
    }
}
