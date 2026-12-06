package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookReleaseDeletedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookRelease release;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookReleaseDeletedEventBuilder() {}

    public static GitHubWebhookReleaseDeletedEventBuilder builder() {
        return new GitHubWebhookReleaseDeletedEventBuilder();
    }

    public static GitHubWebhookReleaseDeletedEventBuilder builder(final GitHubWebhookReleaseDeletedEvent from) {
        return new GitHubWebhookReleaseDeletedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .release(from.release())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookReleaseDeletedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookReleaseDeletedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookReleaseDeletedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookReleaseDeletedEventBuilder release(final GitHubWebhookRelease release) {
        this.release = release;
        return this;
    }

    public GitHubWebhookReleaseDeletedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookReleaseDeletedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookReleaseDeletedEvent build() {
        return new GitHubWebhookReleaseDeletedEvent(enterprise, installation, organization, release, repository, sender);
    }
}
