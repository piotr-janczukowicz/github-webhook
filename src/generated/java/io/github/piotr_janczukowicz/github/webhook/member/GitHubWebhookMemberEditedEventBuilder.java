package io.github.piotr_janczukowicz.github.webhook.member;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookUser;

@Generated
public final class GitHubWebhookMemberEditedEventBuilder {

    private GitHubWebhookMemberEditedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookUser member;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMemberEditedEventBuilder() {}

    public static GitHubWebhookMemberEditedEventBuilder builder() {
        return new GitHubWebhookMemberEditedEventBuilder();
    }

    public static GitHubWebhookMemberEditedEventBuilder builder(final GitHubWebhookMemberEditedEvent from) {
        return new GitHubWebhookMemberEditedEventBuilder()
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .member(from.member())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMemberEditedEventBuilder changes(final GitHubWebhookMemberEditedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookMemberEditedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMemberEditedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMemberEditedEventBuilder member(final GitHubWebhookUser member) {
        this.member = member;
        return this;
    }

    public GitHubWebhookMemberEditedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMemberEditedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMemberEditedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMemberEditedEvent build() {
        return new GitHubWebhookMemberEditedEvent(changes, enterprise, installation, member, organization, repository, sender);
    }
}
