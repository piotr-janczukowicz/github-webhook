package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2EditedEventBuilder {

    private GitHubWebhookProjectsV2EditedChanges changes;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Project projectsV2;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2EditedEventBuilder() {}

    public static GitHubWebhookProjectsV2EditedEventBuilder builder() {
        return new GitHubWebhookProjectsV2EditedEventBuilder();
    }

    public static GitHubWebhookProjectsV2EditedEventBuilder builder(final GitHubWebhookProjectsV2EditedEvent from) {
        return new GitHubWebhookProjectsV2EditedEventBuilder()
                .changes(from.changes())
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2(from.projectsV2())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2EditedEventBuilder changes(final GitHubWebhookProjectsV2EditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectsV2EditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2EditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2EditedEventBuilder projectsV2(final GitHubWebhookProjectsV2Project projectsV2) {
        this.projectsV2 = projectsV2;
        return this;
    }

    public GitHubWebhookProjectsV2EditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2EditedEvent build() {
        return new GitHubWebhookProjectsV2EditedEvent(changes, installation, organization, projectsV2, sender);
    }
}
