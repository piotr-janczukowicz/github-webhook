package io.github.piotr_janczukowicz.github.webhook.milestone;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookMilestoneEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody description;
    private GitHubWebhookIssuesEditedChangesBody dueOn;
    private GitHubWebhookIssuesEditedChangesBody title;

    private GitHubWebhookMilestoneEditedChangesBuilder() {}

    public static GitHubWebhookMilestoneEditedChangesBuilder builder() {
        return new GitHubWebhookMilestoneEditedChangesBuilder();
    }

    public static GitHubWebhookMilestoneEditedChangesBuilder builder(final GitHubWebhookMilestoneEditedChanges from) {
        return new GitHubWebhookMilestoneEditedChangesBuilder()
                .description(from.description())
                .dueOn(from.dueOn())
                .title(from.title());
    }

    public GitHubWebhookMilestoneEditedChangesBuilder description(final GitHubWebhookIssuesEditedChangesBody description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookMilestoneEditedChangesBuilder dueOn(final GitHubWebhookIssuesEditedChangesBody dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    public GitHubWebhookMilestoneEditedChangesBuilder title(final GitHubWebhookIssuesEditedChangesBody title) {
        this.title = title;
        return this;
    }

    public GitHubWebhookMilestoneEditedChanges build() {
        return new GitHubWebhookMilestoneEditedChanges(description, dueOn, title);
    }
}
