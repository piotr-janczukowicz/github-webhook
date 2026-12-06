package io.github.piotr_janczukowicz.github.webhook.project;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectDeletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProject project;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectDeletedEventBuilder() {}

    public static GitHubWebhookProjectDeletedEventBuilder builder() {
        return new GitHubWebhookProjectDeletedEventBuilder();
    }

    public static GitHubWebhookProjectDeletedEventBuilder builder(final GitHubWebhookProjectDeletedEvent from) {
        return new GitHubWebhookProjectDeletedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .project(from.project())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectDeletedEventBuilder project(final GitHubWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitHubWebhookProjectDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectDeletedEvent build() {
        return new GitHubWebhookProjectDeletedEvent(enterprise, installation, organization, project, repository, sender);
    }
}
