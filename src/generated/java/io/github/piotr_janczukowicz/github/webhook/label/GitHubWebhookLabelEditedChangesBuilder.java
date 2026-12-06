package io.github.piotr_janczukowicz.github.webhook.label;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookLabelEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody color;
    private GitHubWebhookIssuesEditedChangesBody description;
    private GitHubWebhookIssuesEditedChangesBody name;

    private GitHubWebhookLabelEditedChangesBuilder() {}

    public static GitHubWebhookLabelEditedChangesBuilder builder() {
        return new GitHubWebhookLabelEditedChangesBuilder();
    }

    public static GitHubWebhookLabelEditedChangesBuilder builder(final GitHubWebhookLabelEditedChanges from) {
        return new GitHubWebhookLabelEditedChangesBuilder()
                .color(from.color())
                .description(from.description())
                .name(from.name());
    }

    public GitHubWebhookLabelEditedChangesBuilder color(final GitHubWebhookIssuesEditedChangesBody color) {
        this.color = color;
        return this;
    }

    public GitHubWebhookLabelEditedChangesBuilder description(final GitHubWebhookIssuesEditedChangesBody description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookLabelEditedChangesBuilder name(final GitHubWebhookIssuesEditedChangesBody name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookLabelEditedChanges build() {
        return new GitHubWebhookLabelEditedChanges(color, description, name);
    }
}
