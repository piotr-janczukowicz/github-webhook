package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectColumnMovedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectColumn projectColumn;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectColumnMovedEventBuilder() {}

    public static GitHubWebhookProjectColumnMovedEventBuilder builder() {
        return new GitHubWebhookProjectColumnMovedEventBuilder();
    }

    public static GitHubWebhookProjectColumnMovedEventBuilder builder(final GitHubWebhookProjectColumnMovedEvent from) {
        return new GitHubWebhookProjectColumnMovedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .projectColumn(from.projectColumn())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectColumnMovedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectColumnMovedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectColumnMovedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectColumnMovedEventBuilder projectColumn(final GitHubWebhookProjectColumn projectColumn) {
        this.projectColumn = projectColumn;
        return this;
    }

    public GitHubWebhookProjectColumnMovedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectColumnMovedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectColumnMovedEvent build() {
        return new GitHubWebhookProjectColumnMovedEvent(enterprise, installation, organization, projectColumn, repository, sender);
    }
}
