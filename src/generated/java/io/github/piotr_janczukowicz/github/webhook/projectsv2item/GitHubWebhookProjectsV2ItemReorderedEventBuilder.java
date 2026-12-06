package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2ItemReorderedEventBuilder {

    private GitHubWebhookProjectsV2ItemReorderedChanges changes;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Item projectsV2Item;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2ItemReorderedEventBuilder() {}

    public static GitHubWebhookProjectsV2ItemReorderedEventBuilder builder() {
        return new GitHubWebhookProjectsV2ItemReorderedEventBuilder();
    }

    public static GitHubWebhookProjectsV2ItemReorderedEventBuilder builder(final GitHubWebhookProjectsV2ItemReorderedEvent from) {
        return new GitHubWebhookProjectsV2ItemReorderedEventBuilder()
                .changes(from.changes())
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2Item(from.projectsV2Item())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2ItemReorderedEventBuilder changes(final GitHubWebhookProjectsV2ItemReorderedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectsV2ItemReorderedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2ItemReorderedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2ItemReorderedEventBuilder projectsV2Item(final GitHubWebhookProjectsV2Item projectsV2Item) {
        this.projectsV2Item = projectsV2Item;
        return this;
    }

    public GitHubWebhookProjectsV2ItemReorderedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2ItemReorderedEvent build() {
        return new GitHubWebhookProjectsV2ItemReorderedEvent(changes, installation, organization, projectsV2Item, sender);
    }
}
