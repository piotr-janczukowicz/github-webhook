package io.github.piotr_janczukowicz.github.webhook.installationtarget;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookInstallationTargetRenamedEventBuilder {

    private GitHubWebhookInstallationTargetRenamedAccount account;
    private GitHubWebhookInstallationTargetRenamedChanges changes;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private String targetType;

    private GitHubWebhookInstallationTargetRenamedEventBuilder() {}

    public static GitHubWebhookInstallationTargetRenamedEventBuilder builder() {
        return new GitHubWebhookInstallationTargetRenamedEventBuilder();
    }

    public static GitHubWebhookInstallationTargetRenamedEventBuilder builder(final GitHubWebhookInstallationTargetRenamedEvent from) {
        return new GitHubWebhookInstallationTargetRenamedEventBuilder()
                .account(from.account())
                .changes(from.changes())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .targetType(from.targetType());
    }

    public GitHubWebhookInstallationTargetRenamedEventBuilder account(final GitHubWebhookInstallationTargetRenamedAccount account) {
        this.account = account;
        return this;
    }

    public GitHubWebhookInstallationTargetRenamedEventBuilder changes(final GitHubWebhookInstallationTargetRenamedChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitHubWebhookInstallationTargetRenamedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookInstallationTargetRenamedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookInstallationTargetRenamedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookInstallationTargetRenamedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookInstallationTargetRenamedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookInstallationTargetRenamedEventBuilder targetType(final String targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitHubWebhookInstallationTargetRenamedEvent build() {
        return new GitHubWebhookInstallationTargetRenamedEvent(account, changes, enterprise, installation, organization, repository, sender, targetType);
    }
}
