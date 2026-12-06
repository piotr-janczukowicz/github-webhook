package io.github.piotr_janczukowicz.github.webhook.team;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookIssuesEditedChangesBody;

@Generated
public final class GitHubWebhookTeamEditedChangesBuilder {

    private GitHubWebhookIssuesEditedChangesBody description;
    private GitHubWebhookIssuesEditedChangesBody name;
    private GitHubWebhookIssuesEditedChangesBody privacy;
    private GitHubWebhookIssuesEditedChangesBody notificationSetting;
    private GitHubWebhookTeamEditedChangesRepository repository;

    private GitHubWebhookTeamEditedChangesBuilder() {}

    public static GitHubWebhookTeamEditedChangesBuilder builder() {
        return new GitHubWebhookTeamEditedChangesBuilder();
    }

    public static GitHubWebhookTeamEditedChangesBuilder builder(final GitHubWebhookTeamEditedChanges from) {
        return new GitHubWebhookTeamEditedChangesBuilder()
                .description(from.description())
                .name(from.name())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .repository(from.repository());
    }

    public GitHubWebhookTeamEditedChangesBuilder description(final GitHubWebhookIssuesEditedChangesBody description) {
        this.description = description;
        return this;
    }

    public GitHubWebhookTeamEditedChangesBuilder name(final GitHubWebhookIssuesEditedChangesBody name) {
        this.name = name;
        return this;
    }

    public GitHubWebhookTeamEditedChangesBuilder privacy(final GitHubWebhookIssuesEditedChangesBody privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubWebhookTeamEditedChangesBuilder notificationSetting(final GitHubWebhookIssuesEditedChangesBody notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubWebhookTeamEditedChangesBuilder repository(final GitHubWebhookTeamEditedChangesRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookTeamEditedChanges build() {
        return new GitHubWebhookTeamEditedChanges(description, name, privacy, notificationSetting, repository);
    }
}
