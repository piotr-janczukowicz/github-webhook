package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2ClosedEventBuilder {

    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Project projectsV2;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2ClosedEventBuilder() {}

    public static GitHubWebhookProjectsV2ClosedEventBuilder builder() {
        return new GitHubWebhookProjectsV2ClosedEventBuilder();
    }

    public static GitHubWebhookProjectsV2ClosedEventBuilder builder(final GitHubWebhookProjectsV2ClosedEvent from) {
        return new GitHubWebhookProjectsV2ClosedEventBuilder()
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2(from.projectsV2())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2ClosedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2ClosedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2ClosedEventBuilder projectsV2(final GitHubWebhookProjectsV2Project projectsV2) {
        this.projectsV2 = projectsV2;
        return this;
    }

    public GitHubWebhookProjectsV2ClosedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2ClosedEvent build() {
        return new GitHubWebhookProjectsV2ClosedEvent(installation, organization, projectsV2, sender);
    }
}
