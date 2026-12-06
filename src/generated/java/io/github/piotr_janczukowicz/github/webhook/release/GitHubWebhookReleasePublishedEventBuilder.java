package io.github.piotr_janczukowicz.github.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookEnterprise;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookForkRepository;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookOrganizationSimple;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleInstallation;
import io.github.piotr_janczukowicz.github.webhook.common.GitHubWebhookSimpleUser;

@Generated
public final class GitHubWebhookReleasePublishedEventBuilder {

    private GitHubWebhookEnterprise enterprise;
    private GitHubWebhookSimpleInstallation installation;
    private GitHubWebhookOrganizationSimple organization;
    private GitHubWebhookRelease release;
    private GitHubWebhookForkRepository repository;
    private GitHubWebhookSimpleUser sender;

    private GitHubWebhookReleasePublishedEventBuilder() {}

    public static GitHubWebhookReleasePublishedEventBuilder builder() {
        return new GitHubWebhookReleasePublishedEventBuilder();
    }

    public static GitHubWebhookReleasePublishedEventBuilder builder(final GitHubWebhookReleasePublishedEvent from) {
        return new GitHubWebhookReleasePublishedEventBuilder()
                .enterprise(from.enterprise())
                .installation(from.installation())
                .organization(from.organization())
                .release(from.release())
                .repository(from.repository())
                .sender(from.sender());
    }

    public GitHubWebhookReleasePublishedEventBuilder enterprise(final GitHubWebhookEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubWebhookReleasePublishedEventBuilder installation(final GitHubWebhookSimpleInstallation installation) {
        this.installation = installation;
        return this;
    }

    public GitHubWebhookReleasePublishedEventBuilder organization(final GitHubWebhookOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubWebhookReleasePublishedEventBuilder release(final GitHubWebhookRelease release) {
        this.release = release;
        return this;
    }

    public GitHubWebhookReleasePublishedEventBuilder repository(final GitHubWebhookForkRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubWebhookReleasePublishedEventBuilder sender(final GitHubWebhookSimpleUser sender) {
        this.sender = sender;
        return this;
    }

    public GitHubWebhookReleasePublishedEvent build() {
        return new GitHubWebhookReleasePublishedEvent(enterprise, installation, organization, release, repository, sender);
    }
}
