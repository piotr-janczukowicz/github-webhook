package io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookProjectsV2StatusUpdate;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder {

    private GitHubWebhookProjectsV2StatusUpdateEditedChanges changes;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2StatusUpdate projectsV2StatusUpdate;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder() {}

    public static GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder builder() {
        return new GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder();
    }

    public static GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder builder(final GitHubWebhookProjectsV2StatusUpdateEditedEvent from) {
        return new GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder()
                .changes(from.changes())
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2StatusUpdate(from.projectsV2StatusUpdate())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder changes(final GitHubWebhookProjectsV2StatusUpdateEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder projectsV2StatusUpdate(final GitHubWebhookProjectsV2StatusUpdate projectsV2StatusUpdate) {
        this.projectsV2StatusUpdate = projectsV2StatusUpdate;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2StatusUpdateEditedEvent build() {
        return new GitHubWebhookProjectsV2StatusUpdateEditedEvent(changes, installation, organization, projectsV2StatusUpdate, sender);
    }
}
