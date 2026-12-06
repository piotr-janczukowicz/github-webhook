package io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlBuilder {

    private String discussionCommentUrl;

    private GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlBuilder() {}

    public static GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlBuilder builder() {
        return new GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlBuilder();
    }

    public static GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlBuilder builder(final GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrl from) {
        return new GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlBuilder()
                .discussionCommentUrl(from.discussionCommentUrl());
    }

    public GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrlBuilder discussionCommentUrl(final String discussionCommentUrl) {
        this.discussionCommentUrl = discussionCommentUrl;
        return this;
    }

    public GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrl build() {
        return new GitHubWebhookWebhookAttributionDiscussionCommentDiscussionCommentUrl(discussionCommentUrl);
    }
}
