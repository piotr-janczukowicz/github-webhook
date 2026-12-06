package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectColumnCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectColumn projectColumn;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectColumnCreatedEventBuilder() {}

    public static GitHubWebhookProjectColumnCreatedEventBuilder builder() {
        return new GitHubWebhookProjectColumnCreatedEventBuilder();
    }

    public static GitHubWebhookProjectColumnCreatedEventBuilder builder(final GitHubWebhookProjectColumnCreatedEvent from) {
        return new GitHubWebhookProjectColumnCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .projectColumn(from.projectColumn())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectColumnCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectColumnCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectColumnCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectColumnCreatedEventBuilder projectColumn(final GitHubWebhookProjectColumn projectColumn) {
        this.projectColumn = projectColumn;
        return this;
    }

    public GitHubWebhookProjectColumnCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectColumnCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectColumnCreatedEvent build() {
        return new GitHubWebhookProjectColumnCreatedEvent(enterprise, installation, organization, projectColumn, repository, sender);
    }
}
