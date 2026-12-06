package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2ItemArchivedEventBuilder {

    private GitHubWebhookProjectsV2ItemArchivedChanges changes;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Item projectsV2Item;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2ItemArchivedEventBuilder() {}

    public static GitHubWebhookProjectsV2ItemArchivedEventBuilder builder() {
        return new GitHubWebhookProjectsV2ItemArchivedEventBuilder();
    }

    public static GitHubWebhookProjectsV2ItemArchivedEventBuilder builder(final GitHubWebhookProjectsV2ItemArchivedEvent from) {
        return new GitHubWebhookProjectsV2ItemArchivedEventBuilder()
                .changes(from.changes())
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2Item(from.projectsV2Item())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2ItemArchivedEventBuilder changes(final GitHubWebhookProjectsV2ItemArchivedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectsV2ItemArchivedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2ItemArchivedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2ItemArchivedEventBuilder projectsV2Item(final GitHubWebhookProjectsV2Item projectsV2Item) {
        this.projectsV2Item = projectsV2Item;
        return this;
    }

    public GitHubWebhookProjectsV2ItemArchivedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2ItemArchivedEvent build() {
        return new GitHubWebhookProjectsV2ItemArchivedEvent(changes, installation, organization, projectsV2Item, sender);
    }
}
