package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubWebhookPinnedIssueCommentBuilder {

    private Instant pinnedAt;
    private GitHubWebhookSimpleUser pinnedBy;

    private GitHubWebhookPinnedIssueCommentBuilder() {}

    public static GitHubWebhookPinnedIssueCommentBuilder builder() {
        return new GitHubWebhookPinnedIssueCommentBuilder();
    }

    public static GitHubWebhookPinnedIssueCommentBuilder builder(final GitHubWebhookPinnedIssueComment from) {
        return new GitHubWebhookPinnedIssueCommentBuilder()
                .pinnedAt(from.pinnedAt())
                .pinnedBy(from.pinnedBy());
    }

    public GitHubWebhookPinnedIssueCommentBuilder pinnedAt(final Instant pinnedAt) {
        this.pinnedAt = pinnedAt;
        return this;
    }

    public GitHubWebhookPinnedIssueCommentBuilder pinnedBy(final GitHubWebhookSimpleUser pinnedBy) {
        this.pinnedBy = pinnedBy;
        return this;
    }

    public GitHubWebhookPinnedIssueComment build() {
        return new GitHubWebhookPinnedIssueComment(pinnedAt, pinnedBy);
    }
}
