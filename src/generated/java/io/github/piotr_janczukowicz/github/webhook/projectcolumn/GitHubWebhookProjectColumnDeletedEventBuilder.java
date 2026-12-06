package io.github.piotr_janczukowicz.github.webhook.projectcolumn;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookProjectColumnDeletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookProjectColumn projectColumn;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookProjectColumnDeletedEventBuilder() {}

    public static GitHubWebhookProjectColumnDeletedEventBuilder builder() {
        return new GitHubWebhookProjectColumnDeletedEventBuilder();
    }

    public static GitHubWebhookProjectColumnDeletedEventBuilder builder(final GitHubWebhookProjectColumnDeletedEvent from) {
        return new GitHubWebhookProjectColumnDeletedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .projectColumn(from.projectColumn())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookProjectColumnDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookProjectColumnDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookProjectColumnDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookProjectColumnDeletedEventBuilder projectColumn(final GitHubWebhookProjectColumn projectColumn) {
        this.projectColumn = projectColumn;
        return this;
    }

    public GitHubWebhookProjectColumnDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookProjectColumnDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookProjectColumnDeletedEvent build() {
        return new GitHubWebhookProjectColumnDeletedEvent(enterprise, installation, organization, projectColumn, repository, sender);
    }
}
