package io.github.piotr_janczukowicz.github.webhook.meta;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookMetaDeletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookMetaDeletedHook hook;
    private long hookId;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookMetaDeletedEventBuilder() {}

    public static GitHubWebhookMetaDeletedEventBuilder builder() {
        return new GitHubWebhookMetaDeletedEventBuilder();
    }

    public static GitHubWebhookMetaDeletedEventBuilder builder(final GitHubWebhookMetaDeletedEvent from) {
        return new GitHubWebhookMetaDeletedEventBuilder()
                .enterprise(from.enterprise())
                .hook(from.hook())
                .hookId(from.hookId())
                .installation(from.installation())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookMetaDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookMetaDeletedEventBuilder hook(final GitHubWebhookMetaDeletedHook hook) {
        this.hook = hook;
        return this;
    }

    public GitHubWebhookMetaDeletedEventBuilder hookId(final long hookId) {
        this.hookId = hookId;
        return this;
    }

    public GitHubWebhookMetaDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookMetaDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookMetaDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookMetaDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookMetaDeletedEvent build() {
        return new GitHubWebhookMetaDeletedEvent(enterprise, hook, hookId, installation, organization, repository, sender);
    }
}
