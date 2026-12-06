package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2CreatedEventBuilder {

    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Project projectsV2;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2CreatedEventBuilder() {}

    public static GitHubWebhookProjectsV2CreatedEventBuilder builder() {
        return new GitHubWebhookProjectsV2CreatedEventBuilder();
    }

    public static GitHubWebhookProjectsV2CreatedEventBuilder builder(final GitHubWebhookProjectsV2CreatedEvent from) {
        return new GitHubWebhookProjectsV2CreatedEventBuilder()
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2(from.projectsV2())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2CreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2CreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2CreatedEventBuilder projectsV2(final GitHubWebhookProjectsV2Project projectsV2) {
        this.projectsV2 = projectsV2;
        return this;
    }

    public GitHubWebhookProjectsV2CreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2CreatedEvent build() {
        return new GitHubWebhookProjectsV2CreatedEvent(installation, organization, projectsV2, sender);
    }
}
