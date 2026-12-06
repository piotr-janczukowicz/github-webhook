package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectsV2StatusUpdate;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder {

    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2StatusUpdate projectsV2StatusUpdate;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder() {}

    public static GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder builder() {
        return new GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder();
    }

    public static GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder builder(final GitHubWebhookProjectsV2StatusUpdateCreatedEvent from) {
        return new GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder()
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2StatusUpdate(from.projectsV2StatusUpdate())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder projectsV2StatusUpdate(final GitHubWebhookProjectsV2StatusUpdate projectsV2StatusUpdate) {
        this.projectsV2StatusUpdate = projectsV2StatusUpdate;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateCreatedEvent build() {
        return new GitHubWebhookProjectsV2StatusUpdateCreatedEvent(installation, organization, projectsV2StatusUpdate, sender);
    }
}
