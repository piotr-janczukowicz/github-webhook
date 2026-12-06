package io.github.piotr_janczukowicz.github.webhook.project;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectClosedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProject project;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectClosedEventBuilder() {}

    public static GitHubWebhookProjectClosedEventBuilder builder() {
        return new GitHubWebhookProjectClosedEventBuilder();
    }

    public static GitHubWebhookProjectClosedEventBuilder builder(final GitHubWebhookProjectClosedEvent from) {
        return new GitHubWebhookProjectClosedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .project(from.project())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectClosedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectClosedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectClosedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectClosedEventBuilder project(final GitHubWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitHubWebhookProjectClosedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectClosedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectClosedEvent build() {
        return new GitHubWebhookProjectClosedEvent(enterprise, installation, organization, project, repository, sender);
    }
}
