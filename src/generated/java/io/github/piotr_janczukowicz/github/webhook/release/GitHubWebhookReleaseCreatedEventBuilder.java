package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookReleaseCreatedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookRelease release;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookReleaseCreatedEventBuilder() {}

    public static GitHubWebhookReleaseCreatedEventBuilder builder() {
        return new GitHubWebhookReleaseCreatedEventBuilder();
    }

    public static GitHubWebhookReleaseCreatedEventBuilder builder(final GitHubWebhookReleaseCreatedEvent from) {
        return new GitHubWebhookReleaseCreatedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .release(from.release())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookReleaseCreatedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookReleaseCreatedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookReleaseCreatedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookReleaseCreatedEventBuilder release(final GitHubWebhookRelease release) {
        this.release = release;
        return this;
    }

    public GitHubWebhookReleaseCreatedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookReleaseCreatedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookReleaseCreatedEvent build() {
        return new GitHubWebhookReleaseCreatedEvent(enterprise, installation, organization, release, repository, sender);
    }
}
