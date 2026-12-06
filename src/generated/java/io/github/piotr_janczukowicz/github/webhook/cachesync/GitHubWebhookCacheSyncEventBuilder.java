package io.github.piotr_janczukowicz.github.webhook.cachesync;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookCacheSyncEventBuilder {

    private String after;
    private String before;
    private String cacheLocation;
    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private String ref;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookCacheSyncEventBuilder() {}

    public static GitHubWebhookCacheSyncEventBuilder builder() {
        return new GitHubWebhookCacheSyncEventBuilder();
    }

    public static GitHubWebhookCacheSyncEventBuilder builder(final GitHubWebhookCacheSyncEvent from) {
        return new GitHubWebhookCacheSyncEventBuilder()
                .after(from.after())
                .before(from.before())
                .cacheLocation(from.cacheLocation())
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .ref(from.ref())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookCacheSyncEventBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitHubWebhookCacheSyncEventBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitHubWebhookCacheSyncEventBuilder cacheLocation(final String cacheLocation) {
        this.cacheLocation = cacheLocation;
        return this;
    }

    public GitHubWebhookCacheSyncEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookCacheSyncEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookCacheSyncEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookCacheSyncEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWebhookCacheSyncEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookCacheSyncEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookCacheSyncEvent build() {
        return new GitHubWebhookCacheSyncEvent(after, before, cacheLocation, enterprise, installation, organization, ref, repository, sender);
    }
}
