package io.github.piotr_janczukowicz.github.webhook.projectsv2;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectsV2DeletedEventBuilder {

    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectsV2Project projectsV2;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectsV2DeletedEventBuilder() {}

    public static GitHubWebhookProjectsV2DeletedEventBuilder builder() {
        return new GitHubWebhookProjectsV2DeletedEventBuilder();
    }

    public static GitHubWebhookProjectsV2DeletedEventBuilder builder(final GitHubWebhookProjectsV2DeletedEvent from) {
        return new GitHubWebhookProjectsV2DeletedEventBuilder()
                .installation(from.installation())
                .organization(from.organization())
                .projectsV2(from.projectsV2())
                .sender(from.sender());
    }

    public GitHubWebhookProjectsV2DeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectsV2DeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectsV2DeletedEventBuilder projectsV2(final GitHubWebhookProjectsV2Project projectsV2) {
        this.projectsV2 = projectsV2;
        return this;
    }

    public GitHubWebhookProjectsV2DeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectsV2DeletedEvent build() {
        return new GitHubWebhookProjectsV2DeletedEvent(installation, organization, projectsV2, sender);
    }
}
