package io.github.piotr_janczukowicz.github.webhook.repository;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookRepositoryPublicizedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookRepositoryPublicizedEventBuilder() {}

    public static GitHubWebhookRepositoryPublicizedEventBuilder builder() {
        return new GitHubWebhookRepositoryPublicizedEventBuilder();
    }

    public static GitHubWebhookRepositoryPublicizedEventBuilder builder(final GitHubWebhookRepositoryPublicizedEvent from) {
        return new GitHubWebhookRepositoryPublicizedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookRepositoryPublicizedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookRepositoryPublicizedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookRepositoryPublicizedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookRepositoryPublicizedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookRepositoryPublicizedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookRepositoryPublicizedEvent build() {
        return new GitHubWebhookRepositoryPublicizedEvent(enterprise, installation, organization, repository, sender);
    }
}
