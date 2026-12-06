package io.github.piotr_janczukowicz.github.webhook.projectsv2item;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2ItemDeletedEventBuilder {

    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Item projectsV2Item;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2ItemDeletedEventBuilder() {}

    public static GitHubWebhookProjectsV2ItemDeletedEventBuilder builder() {
        return new GitHubWebhookProjectsV2ItemDeletedEventBuilder();
    }

    public static GitHubWebhookProjectsV2ItemDeletedEventBuilder builder(final GitHubWebhookProjectsV2ItemDeletedEvent from) {
        return new GitHubWebhookProjectsV2ItemDeletedEventBuilder()
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2Item(from.projectsV2Item())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2ItemDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2ItemDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2ItemDeletedEventBuilder projectsV2Item(final GitHubWebhookProjectsV2Item projectsV2Item) {
        this.projectsV2Item = projectsV2Item;
        return this;
    }

    public GitHubWebhookProjectsV2ItemDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2ItemDeletedEvent build() {
        return new GitHubWebhookProjectsV2ItemDeletedEvent(installation, organization, projectsV2Item, sender);
    }
}
