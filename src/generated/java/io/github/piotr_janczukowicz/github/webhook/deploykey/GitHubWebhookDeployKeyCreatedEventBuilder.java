package io.github.piotr_janczukowicz.github.webhook.deploykey;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDeployKeyCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookDeployKeyCreatedKey key;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDeployKeyCreatedEventBuilder() {}

    public static GitHubWebhookDeployKeyCreatedEventBuilder builder() {
        return new GitHubWebhookDeployKeyCreatedEventBuilder();
    }

    public static GitHubWebhookDeployKeyCreatedEventBuilder builder(final GitHubWebhookDeployKeyCreatedEvent from) {
        return new GitHubWebhookDeployKeyCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .key(from.key())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDeployKeyCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedEventBuilder key(final GitHubWebhookDeployKeyCreatedKey key) {
        this.key = key;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDeployKeyCreatedEvent build() {
        return new GitHubWebhookDeployKeyCreatedEvent(enterprise, installation, key, organization, repository, sender);
    }
}
