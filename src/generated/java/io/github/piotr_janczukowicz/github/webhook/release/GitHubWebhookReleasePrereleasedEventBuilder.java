package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookReleasePrereleasedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookRelease release;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookReleasePrereleasedEventBuilder() {}

    public static GitHubWebhookReleasePrereleasedEventBuilder builder() {
        return new GitHubWebhookReleasePrereleasedEventBuilder();
    }

    public static GitHubWebhookReleasePrereleasedEventBuilder builder(final GitHubWebhookReleasePrereleasedEvent from) {
        return new GitHubWebhookReleasePrereleasedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .release(from.release())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookReleasePrereleasedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookReleasePrereleasedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookReleasePrereleasedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookReleasePrereleasedEventBuilder release(final GitHubWebhookRelease release) {
        this.release = release;
        return this;
    }

    public GitHubWebhookReleasePrereleasedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookReleasePrereleasedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookReleasePrereleasedEvent build() {
        return new GitHubWebhookReleasePrereleasedEvent(enterprise, installation, organization, release, repository, sender);
    }
}
