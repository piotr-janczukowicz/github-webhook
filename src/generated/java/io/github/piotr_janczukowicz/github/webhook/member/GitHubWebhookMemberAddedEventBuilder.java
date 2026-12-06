package io.github.piotr_janczukowicz.github.webhook.member;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookMemberAddedEventBuilder {

    private GitHubWebhookMemberAddedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookUser member;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMemberAddedEventBuilder() {}

    public static GitHubWebhookMemberAddedEventBuilder builder() {
        return new GitHubWebhookMemberAddedEventBuilder();
    }

    public static GitHubWebhookMemberAddedEventBuilder builder(final GitHubWebhookMemberAddedEvent from) {
        return new GitHubWebhookMemberAddedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .member(from.member())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMemberAddedEventBuilder changes(final GitHubWebhookMemberAddedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookMemberAddedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMemberAddedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMemberAddedEventBuilder member(final GitHubWebhookUser member) {
        this.member = member;
        return this;
    }

    public GitHubWebhookMemberAddedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMemberAddedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMemberAddedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMemberAddedEvent build() {
        return new GitHubWebhookMemberAddedEvent(changes, enterprise, installation, member, organization, repository, sender);
    }
}
