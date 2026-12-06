package io.github.piotr_janczukowicz.github.webhook.project;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectReopenedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProject project;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectReopenedEventBuilder() {}

    public static GitHubWebhookProjectReopenedEventBuilder builder() {
        return new GitHubWebhookProjectReopenedEventBuilder();
    }

    public static GitHubWebhookProjectReopenedEventBuilder builder(final GitHubWebhookProjectReopenedEvent from) {
        return new GitHubWebhookProjectReopenedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .project(from.project())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectReopenedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectReopenedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectReopenedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectReopenedEventBuilder project(final GitHubWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitHubWebhookProjectReopenedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectReopenedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectReopenedEvent build() {
        return new GitHubWebhookProjectReopenedEvent(enterprise, installation, organization, project, repository, sender);
    }
}
