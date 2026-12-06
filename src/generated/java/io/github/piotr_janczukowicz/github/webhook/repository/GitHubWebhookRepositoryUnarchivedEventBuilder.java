package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRepositoryUnarchivedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookRepositoryUnarchivedEventBuilder() {}

    public static GitHubWebhookRepositoryUnarchivedEventBuilder builder() {
        return new GitHubWebhookRepositoryUnarchivedEventBuilder();
    }

    public static GitHubWebhookRepositoryUnarchivedEventBuilder builder(final GitHubWebhookRepositoryUnarchivedEvent from) {
        return new GitHubWebhookRepositoryUnarchivedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookRepositoryUnarchivedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRepositoryUnarchivedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRepositoryUnarchivedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRepositoryUnarchivedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRepositoryUnarchivedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRepositoryUnarchivedEvent build() {
        return new GitHubWebhookRepositoryUnarchivedEvent(enterprise, installation, organization, repository, sender);
    }
}
