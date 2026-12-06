package io.github.piotr_janczukowicz.github.webhook.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookMilestoneState;

@Generated
public final class GitHubWebhookIssuesStatusChangedChangesStateBuilder {

    private GitHubWebhookMilestoneState from;

    private GitHubWebhookIssuesStatusChangedChangesStateBuilder() {}

    public static GitHubWebhookIssuesStatusChangedChangesStateBuilder builder() {
        return new GitHubWebhookIssuesStatusChangedChangesStateBuilder();
    }

    public static GitHubWebhookIssuesStatusChangedChangesStateBuilder builder(final GitHubWebhookIssuesStatusChangedChangesState source) {
        return new GitHubWebhookIssuesStatusChangedChangesStateBuilder()
                .from(source.from());
    }

    public GitHubWebhookIssuesStatusChangedChangesStateBuilder from(final GitHubWebhookMilestoneState from) {
        this.from = from;
        return this;
    }

    public GitHubWebhookIssuesStatusChangedChangesState build() {
        return new GitHubWebhookIssuesStatusChangedChangesState(from);
    }
}
