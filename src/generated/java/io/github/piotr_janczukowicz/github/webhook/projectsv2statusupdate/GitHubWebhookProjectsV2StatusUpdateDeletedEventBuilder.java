package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectsV2StatusUpdate;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder {

    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2StatusUpdate projectsV2StatusUpdate;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder() {}

    public static GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder builder() {
        return new GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder();
    }

    public static GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder builder(final GitHubWebhookProjectsV2StatusUpdateDeletedEvent from) {
        return new GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder()
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2StatusUpdate(from.projectsV2StatusUpdate())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder projectsV2StatusUpdate(final GitHubWebhookProjectsV2StatusUpdate projectsV2StatusUpdate) {
        this.projectsV2StatusUpdate = projectsV2StatusUpdate;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateDeletedEvent build() {
        return new GitHubWebhookProjectsV2StatusUpdateDeletedEvent(installation, organization, projectsV2StatusUpdate, sender);
    }
}
