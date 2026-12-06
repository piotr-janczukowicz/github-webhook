package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2ItemCreatedEventBuilder {

    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Item projectsV2Item;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2ItemCreatedEventBuilder() {}

    public static GitHubWebhookProjectsV2ItemCreatedEventBuilder builder() {
        return new GitHubWebhookProjectsV2ItemCreatedEventBuilder();
    }

    public static GitHubWebhookProjectsV2ItemCreatedEventBuilder builder(final GitHubWebhookProjectsV2ItemCreatedEvent from) {
        return new GitHubWebhookProjectsV2ItemCreatedEventBuilder()
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2Item(from.projectsV2Item())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2ItemCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2ItemCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2ItemCreatedEventBuilder projectsV2Item(final GitHubWebhookProjectsV2Item projectsV2Item) {
        this.projectsV2Item = projectsV2Item;
        return this;
    }

    public GitHubWebhookProjectsV2ItemCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2ItemCreatedEvent build() {
        return new GitHubWebhookProjectsV2ItemCreatedEvent(installation, organization, projectsV2Item, sender);
    }
}
