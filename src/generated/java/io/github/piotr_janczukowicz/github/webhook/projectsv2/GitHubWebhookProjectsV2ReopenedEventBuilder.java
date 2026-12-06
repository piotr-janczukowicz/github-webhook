package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2ReopenedEventBuilder {

    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Project projectsV2;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2ReopenedEventBuilder() {}

    public static GitHubWebhookProjectsV2ReopenedEventBuilder builder() {
        return new GitHubWebhookProjectsV2ReopenedEventBuilder();
    }

    public static GitHubWebhookProjectsV2ReopenedEventBuilder builder(final GitHubWebhookProjectsV2ReopenedEvent from) {
        return new GitHubWebhookProjectsV2ReopenedEventBuilder()
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2(from.projectsV2())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2ReopenedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2ReopenedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2ReopenedEventBuilder projectsV2(final GitHubWebhookProjectsV2Project projectsV2) {
        this.projectsV2 = projectsV2;
        return this;
    }

    public GitHubWebhookProjectsV2ReopenedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2ReopenedEvent build() {
        return new GitHubWebhookProjectsV2ReopenedEvent(installation, organization, projectsV2, sender);
    }
}
