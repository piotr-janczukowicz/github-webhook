package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectCardEditedChangesNote;

@Generated
public final class GitHubWebhookIssuesStatusChangedChangesBuilder {

    private GitHubWebhookIssuesStatusChangedChangesStatus status;
    private GitHubWebhookIssuesStatusChangedChangesState state;
    private GitHubWebhookProjectCardEditedChangesNote stateReason;

    private GitHubWebhookIssuesStatusChangedChangesBuilder() {}

    public static GitHubWebhookIssuesStatusChangedChangesBuilder builder() {
        return new GitHubWebhookIssuesStatusChangedChangesBuilder();
    }

    public static GitHubWebhookIssuesStatusChangedChangesBuilder builder(final GitHubWebhookIssuesStatusChangedChanges from) {
        return new GitHubWebhookIssuesStatusChangedChangesBuilder()
                .status(from.status())
                .state(from.state())
                .stateReason(from.stateReason());
    }

    public GitHubWebhookIssuesStatusChangedChangesBuilder status(final GitHubWebhookIssuesStatusChangedChangesStatus status) {
        this.status = status;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedChangesBuilder state(final GitHubWebhookIssuesStatusChangedChangesState state) {
        this.state = state;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedChangesBuilder stateReason(final GitHubWebhookProjectCardEditedChangesNote stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedChanges build() {
        return new GitHubWebhookIssuesStatusChangedChanges(status, state, stateReason);
    }
}
