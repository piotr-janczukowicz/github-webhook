package io.github.piotr_janczukowicz.github.webhook.deploykey;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookDeployKeyDeletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookDeployKeyCreatedKey key;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookDeployKeyDeletedEventBuilder() {}

    public static GitHubWebhookDeployKeyDeletedEventBuilder builder() {
        return new GitHubWebhookDeployKeyDeletedEventBuilder();
    }

    public static GitHubWebhookDeployKeyDeletedEventBuilder builder(final GitHubWebhookDeployKeyDeletedEvent from) {
        return new GitHubWebhookDeployKeyDeletedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .key(from.key())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookDeployKeyDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookDeployKeyDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookDeployKeyDeletedEventBuilder key(final GitHubWebhookDeployKeyCreatedKey key) {
        this.key = key;
        return this;
    }

    public GitHubWebhookDeployKeyDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookDeployKeyDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookDeployKeyDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookDeployKeyDeletedEvent build() {
        return new GitHubWebhookDeployKeyDeletedEvent(enterprise, installation, key, organization, repository, sender);
    }
}
