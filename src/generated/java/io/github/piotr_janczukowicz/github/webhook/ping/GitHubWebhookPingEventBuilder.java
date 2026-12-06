package io.github.piotr_janczukowicz.github.webhook.ping;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookPingEventBuilder {

    private GitHubWebhookPingHook hook;
    private Long hookId;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;
    private String zen;

    private GitHubWebhookPingEventBuilder() {}

    public static GitHubWebhookPingEventBuilder builder() {
        return new GitHubWebhookPingEventBuilder();
    }

    public static GitHubWebhookPingEventBuilder builder(final GitHubWebhookPingEvent from) {
        return new GitHubWebhookPingEventBuilder()
                .hook(from.hook())
                .hookId(from.hookId())
                .organization(from.organization())
                .repository(from.repository())
                .sender(from.sender())
                .zen(from.zen());
    }

    public GitHubWebhookPingEventBuilder hook(final GitHubWebhookPingHook hook) {
        this.hook = hook;
        return this;
    }

    public GitHubWebhookPingEventBuilder hookId(final Long hookId) {
        this.hookId = hookId;
        return this;
    }

    public GitHubWebhookPingEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookPingEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookPingEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookPingEventBuilder zen(final String zen) {
        this.zen = zen;
        return this;
    }

    public GitHubWebhookPingEvent build() {
        return new GitHubWebhookPingEvent(hook, hookId, organization, repository, sender, zen);
    }
}
