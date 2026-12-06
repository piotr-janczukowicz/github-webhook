package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2ItemEditedEventBuilder {

    private GitHubWebhookProjectsV2ItemEditedChanges changes;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Item projectsV2Item;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2ItemEditedEventBuilder() {}

    public static GitHubWebhookProjectsV2ItemEditedEventBuilder builder() {
        return new GitHubWebhookProjectsV2ItemEditedEventBuilder();
    }

    public static GitHubWebhookProjectsV2ItemEditedEventBuilder builder(final GitHubWebhookProjectsV2ItemEditedEvent from) {
        return new GitHubWebhookProjectsV2ItemEditedEventBuilder()
                .changes(from.changes())
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2Item(from.projectsV2Item())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2ItemEditedEventBuilder changes(final GitHubWebhookProjectsV2ItemEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedEventBuilder projectsV2Item(final GitHubWebhookProjectsV2Item projectsV2Item) {
        this.projectsV2Item = projectsV2Item;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2ItemEditedEvent build() {
        return new GitHubWebhookProjectsV2ItemEditedEvent(changes, installation, organization, projectsV2Item, sender);
    }
}
