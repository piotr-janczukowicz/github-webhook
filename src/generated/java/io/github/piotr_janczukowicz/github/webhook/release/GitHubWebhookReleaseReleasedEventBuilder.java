package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookReleaseReleasedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookRelease release;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookReleaseReleasedEventBuilder() {}

    public static GitHubWebhookReleaseReleasedEventBuilder builder() {
        return new GitHubWebhookReleaseReleasedEventBuilder();
    }

    public static GitHubWebhookReleaseReleasedEventBuilder builder(final GitHubWebhookReleaseReleasedEvent from) {
        return new GitHubWebhookReleaseReleasedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .release(from.release())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookReleaseReleasedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookReleaseReleasedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookReleaseReleasedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookReleaseReleasedEventBuilder release(final GitHubWebhookRelease release) {
        this.release = release;
        return this;
    }

    public GitHubWebhookReleaseReleasedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookReleaseReleasedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookReleaseReleasedEvent build() {
        return new GitHubWebhookReleaseReleasedEvent(enterprise, installation, organization, release, repository, sender);
    }
}
