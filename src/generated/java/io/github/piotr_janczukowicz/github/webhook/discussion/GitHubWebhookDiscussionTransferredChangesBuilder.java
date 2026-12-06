package io.github.piotr_janczukowicz.github.webhook.discussion;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookDiscussion;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;

@Generated
public final class GitHubWebhookDiscussionTransferredChangesBuilder {

    private GitHubWebhookDiscussion newDiscussion;
    private GitHubWebhookForkRepository newRepository;

    private GitHubWebhookDiscussionTransferredChangesBuilder() {}

    public static GitHubWebhookDiscussionTransferredChangesBuilder builder() {
        return new GitHubWebhookDiscussionTransferredChangesBuilder();
    }

    public static GitHubWebhookDiscussionTransferredChangesBuilder builder(final GitHubWebhookDiscussionTransferredChanges from) {
        return new GitHubWebhookDiscussionTransferredChangesBuilder()
                .newDiscussion(from.newDiscussion())
                .newRepository(from.newRepository());
    }

    public GitHubWebhookDiscussionTransferredChangesBuilder newDiscussion(final GitHubWebhookDiscussion newDiscussion) {
        this.newDiscussion = newDiscussion;
        return this;
    }

    public GitHubWebhookDiscussionTransferredChangesBuilder newRepository(final GitHubWebhookForkRepository newRepository) {
        this.newRepository = newRepository;
        return this;
    }

    public GitHubWebhookDiscussionTransferredChanges build() {
        return new GitHubWebhookDiscussionTransferredChanges(newDiscussion, newRepository);
    }
}
