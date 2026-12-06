package io.github.piotr_janczukowicz.github.webhook.discussioncomment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookDiscussionCommentEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody body;

    private GitHubWebhookDiscussionCommentEditedChangesBuilder() {}

    public static GitHubWebhookDiscussionCommentEditedChangesBuilder builder() {
        return new GitHubWebhookDiscussionCommentEditedChangesBuilder();
    }

    public static GitHubWebhookDiscussionCommentEditedChangesBuilder builder(final GitHubWebhookDiscussionCommentEditedChanges from) {
        return new GitHubWebhookDiscussionCommentEditedChangesBuilder()
                .body(from.body());
    }

    public GitHubWebhookDiscussionCommentEditedChangesBuilder body(final GitHubWebhookIssuesEditedChangesBody body) {
        this.body = body;
        return this;
    }

    public GitHubWebhookDiscussionCommentEditedChanges build() {
        return new GitHubWebhookDiscussionCommentEditedChanges(body);
    }
}
