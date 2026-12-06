package io.github.piotr_janczukowicz.github.webhook.organization;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookOrganizationRenamedEventBuilder {

    private GitHubWebhookOrganizationRenamedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookMembership membership;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookOrganizationRenamedEventBuilder() {}

    public static GitHubWebhookOrganizationRenamedEventBuilder builder() {
        return new GitHubWebhookOrganizationRenamedEventBuilder();
    }

    public static GitHubWebhookOrganizationRenamedEventBuilder builder(final GitHubWebhookOrganizationRenamedEvent from) {
        return new GitHubWebhookOrganizationRenamedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .membership(from.membership())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookOrganizationRenamedEventBuilder changes(final GitHubWebhookOrganizationRenamedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookOrganizationRenamedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookOrganizationRenamedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookOrganizationRenamedEventBuilder membership(final GitHubWebhookMembership membership) {
        this.membership = membership;
        return this;
    }

    public GitHubWebhookOrganizationRenamedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookOrganizationRenamedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookOrganizationRenamedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookOrganizationRenamedEvent build() {
        return new GitHubWebhookOrganizationRenamedEvent(changes, enterprise, installation, membership, organization, repository, sender);
    }
}
