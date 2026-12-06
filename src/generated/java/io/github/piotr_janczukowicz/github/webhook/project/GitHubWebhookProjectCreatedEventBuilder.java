package io.github.piotr_janczukowicz.github.webhook.project;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProject project;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectCreatedEventBuilder() {}

    public static GitHubWebhookProjectCreatedEventBuilder builder() {
        return new GitHubWebhookProjectCreatedEventBuilder();
    }

    public static GitHubWebhookProjectCreatedEventBuilder builder(final GitHubWebhookProjectCreatedEvent from) {
        return new GitHubWebhookProjectCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .project(from.project())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectCreatedEventBuilder project(final GitHubWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitHubWebhookProjectCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectCreatedEvent build() {
        return new GitHubWebhookProjectCreatedEvent(enterprise, installation, organization, project, repository, sender);
    }
}
