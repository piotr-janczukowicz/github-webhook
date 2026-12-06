package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectColumnEditedEventBuilder {

    private GitHubWebhookProjectColumnEditedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectColumn projectColumn;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectColumnEditedEventBuilder() {}

    public static GitHubWebhookProjectColumnEditedEventBuilder builder() {
        return new GitHubWebhookProjectColumnEditedEventBuilder();
    }

    public static GitHubWebhookProjectColumnEditedEventBuilder builder(final GitHubWebhookProjectColumnEditedEvent from) {
        return new GitHubWebhookProjectColumnEditedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .projectColumn(from.projectColumn())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectColumnEditedEventBuilder changes(final GitHubWebhookProjectColumnEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookProjectColumnEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectColumnEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectColumnEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectColumnEditedEventBuilder projectColumn(final GitHubWebhookProjectColumn projectColumn) {
        this.projectColumn = projectColumn;
        return this;
    }

    public GitHubWebhookProjectColumnEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectColumnEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectColumnEditedEvent build() {
        return new GitHubWebhookProjectColumnEditedEvent(changes, enterprise, installation, organization, projectColumn, repository, sender);
    }
}
