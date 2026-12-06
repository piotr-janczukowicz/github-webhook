package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2ItemConvertedEventBuilder {

    private GitHubWebhookProjectsV2ItemConvertedChanges changes;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Item projectsV2Item;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2ItemConvertedEventBuilder() {}

    public static GitHubWebhookProjectsV2ItemConvertedEventBuilder builder() {
        return new GitHubWebhookProjectsV2ItemConvertedEventBuilder();
    }

    public static GitHubWebhookProjectsV2ItemConvertedEventBuilder builder(final GitHubWebhookProjectsV2ItemConvertedEvent from) {
        return new GitHubWebhookProjectsV2ItemConvertedEventBuilder()
                .changes(from.changes())
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2Item(from.projectsV2Item())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2ItemConvertedEventBuilder changes(final GitHubWebhookProjectsV2ItemConvertedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectsV2ItemConvertedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2ItemConvertedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2ItemConvertedEventBuilder projectsV2Item(final GitHubWebhookProjectsV2Item projectsV2Item) {
        this.projectsV2Item = projectsV2Item;
        return this;
    }

    public GitHubWebhookProjectsV2ItemConvertedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2ItemConvertedEvent build() {
        return new GitHubWebhookProjectsV2ItemConvertedEvent(changes, installation, organization, projectsV2Item, sender);
    }
}
